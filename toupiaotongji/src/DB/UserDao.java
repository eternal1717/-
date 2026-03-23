package DB;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Entity.User;

// `UserDao`类作为数据访问对象（Data Access Object），主要负责与数据库中的`User`表进行交互，执行各种针对用户数据的操作，如查询、插入、更新、删除等，现在新增了对投票相关功能涉及的数据操作支持
public class UserDao {

    /**
     * 成员方法1：通过用户名和用户密码，获取一个用户对象
     * 此方法用于根据给定的用户名和密码从数据库中查找对应的用户信息，并将其封装成 `User` 对象返回，若找不到匹配的用户则返回 `null`。
     * 常用于用户登录验证等场景，通过输入的用户名和密码来确认用户是否合法存在于系统中。
     *
     * @param name 用户名
     *            传入的用户名是用于在数据库 `user` 表中查找匹配记录的条件之一，需要与数据库中存储的用户名格式一致（例如大小写敏感等情况需注意）。
     * @param pass 用户密码
     *            传入的用户密码同样作为查找匹配记录的关键条件，用于验证用户身份，也需要与数据库中存储的密码格式相符。
     * @return 返回匹配用户名和密码的用户对象，如果不存在则返回 `null`。
     * 返回的 `User` 对象包含了从数据库中获取到的该用户的各项信息（如 `id`、`name`、`password`、`voted_for` 等），方便后续在业务逻辑中使用该用户信息进行其他操作。
     */
    public static User getUser(String name, String pass) {
        User user = null;
        // 判断用户名和密码至少有一个不为 `null`，才进行后续查询操作
        // 避免传入的参数都为空时执行不必要的数据库查询，提高效率并防止出现潜在的空指针异常等问题。
        if (name!= null || pass!= null) {
            // 构造按照用户名和密码查询用户的 SQL 查询语句，注意这里拼接字符串构建 SQL 语句的方式存在 SQL 注入风险，实际应用中建议使用参数化查询
            String sql = "select * from user where name=" + "'" + name + "' and password="
                    + "'" + pass + "'";
            ResultSet rs = BaseDB.executeQuery(sql);
            try {
                // 处理查询结果，将结果集中的数据封装到用户对象中
                if (rs.next()) {
                    user = new User();
                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setPassword(rs.getString("password"));
                    // 获取投票目标字段的值并设置到用户对象中
                    user.setVotedFor(rs.getInt("voted_for"));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return user;
    }

    /**
     * 成员方法5：添加新用户，现在新增了传入投票目标的参数，用于在插入用户时同时设置投票目标信息
     * 该方法用于向数据库的 `user` 表中插入一条新的用户记录，同时设置该用户投票给的目标用户编号信息，插入成功返回影响的行数（通常为 1），失败则返回 0 或其他负数。
     * 常用于用户注册等场景，创建新用户并关联其投票相关的初始设置。
     *
     * @param name 新用户的用户名
     *            要插入的新用户的用户名，需要符合数据库中 `user` 表对 `name` 字段的格式要求（例如长度限制、字符类型等）。
     * @param pass 新用户的密码
     *            新用户的密码信息，同样要遵循数据库表中对应字段的格式规范，且出于安全考虑，密码一般应进行加密存储（这里只是简单插入，实际应用可优化）。
     * @param votedFor 新用户投票给的目标用户的编号（这里假设存储用户编号，可根据实际调整）
     *            表示新用户初始投票指向的目标用户在数据库中的唯一标识编号，该编号需对应数据库中已存在的有效用户记录。
     * @return 返回插入操作影响的行数，成功插入则返回 1，失败返回 0 或其他负数。
     * 通过返回值可以判断插入操作是否成功执行，方便在调用该方法的上层业务逻辑中进行相应的处理（比如提示用户注册成功或失败等）。
     */
    public static int InsertUser(String name, String pass, int votedFor) {
        int rtn = 0;
        // 构造添加用户的 SQL 更新语句，包含新的 `votedFor` 字段，同样存在 SQL 注入风险，建议使用参数化查询
        // 这里拼接字符串构建 SQL 语句，如果传入的参数包含特殊字符或者恶意构造的内容，可能会破坏 SQL 语句的正常逻辑，导致数据插入异常或者安全漏洞。
        String sql = "insert into user (name,password,voted_for) values ('" + name.trim().toString() + "','" + pass + "'," + votedFor + ")";

        rtn = BaseDB.executeUpdate(sql);
        return rtn;
    }

    /**
     * 成员方法4：查询所有用户对象，并返回用户对象列表，现在查询结果中包含投票目标信息
     * 此方法用于从数据库中获取所有用户的记录信息，并将每条记录封装成 `User` 对象后放入列表中返回，
     * 例如可以用于在系统后台展示所有用户列表，或者进行一些针对全体用户的统计分析等场景。
     *
     * @return 返回包含所有用户对象的列表，每个用户对象中包含投票目标信息。
     * 返回的列表可以方便地进行遍历操作，获取每个用户的详细信息，包括 `id`、`name`、`password`、`voted_for` 等，以便在业务层进行各种不同的处理需求。
     */
    public static List<User> selectUserList() {
        User user = null;
        // 创建一个用于存放用户对象的列表
        // 该列表将用于存储从数据库查询出来的所有用户信息对应的 `User` 对象，后续通过遍历结果集把每个用户的数据封装进 `User` 对象并添加到这个列表中。
        List<User> list = new ArrayList<User>();
        // 构造查询所有用户的 SQL 查询语句
        String sql = "select * from user";
        ResultSet rs = BaseDB.executeQuery(sql);
        try {
            // 遍历结果集，将每条记录封装成用户对象并添加到列表中，同时设置投票目标信息
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setPassword(rs.getString("password"));
                user.setVotedFor(rs.getInt("voted_for"));
                list.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * 成员方法4：按照字符串类型属性值查询条件，获取用户对象列表，现在查询结果中包含投票目标信息
     * 此方法根据传入的指定字段名和对应的值（用于模糊查询情况），从数据库中查找符合条件的用户记录，并返回包含这些用户信息的 `User` 对象列表，方便进行有条件的用户数据筛选与获取。
     * 例如可以根据用户名的部分内容进行模糊查找用户，常用于搜索功能等场景，让用户可以通过部分关键信息查找相关用户。
     *
     * @param field 查询的字段名，如 "name"、"password"、"voted_for" 等
     *            传入的字段名指定了按照哪个数据库表中的字段进行条件筛选查询，需要确保该字段名在 `user` 表中是存在且有效的。
     * @param value 查询的字段对应的值，用于模糊查询（如果适用）
     *            该值是与指定字段进行匹配的值，如果进行模糊查询（使用 `like` 操作符时），可以传入包含通配符（`%`）的字符串来表示模糊匹配的模式。
     * @return 返回符合查询条件的用户对象列表，每个用户对象中包含投票目标信息。
     * 返回的列表与 `selectUserList()` 方法返回的类似，只是这里是经过条件筛选后的用户数据列表，方便在业务逻辑中针对特定条件下的用户进行相应操作。
     */
    public static List<User> selectUserList(String field, String value) {
        String sql = "select * from user";
        // 如果传入的查询值不为 `null` 且长度大于 0，以及字段名也不为 `null`，则构造模糊查询的 SQL 语句
        // 只有当传入的字段名和值都有效时，才构建模糊查询语句，否则就执行普通的查询所有用户操作（后续调用 `selectUserList(sql)` 方法）。
        if ((value!= null && value.length() > 0) && field!= null) {
            sql = "select * from user where " + field + " like '%" + value + "%'";
        }
        // 调用另一个重载的 `selectUserList` 方法执行查询并返回结果列表，结果中包含投票目标信息
        return selectUserList(sql);
    }

    /**
     * 成员方法2：通过 `sql` 查询语句，获取用户对象列表，现在确保从结果集中获取并设置投票目标信息到用户对象
     * 此方法根据传入的完整 SQL 查询语句从数据库获取相应的用户记录，并将其封装成 `User` 对象列表返回，给予了更大的灵活性，可以执行各种自定义的查询操作并获取结果。
     * 例如可以传入复杂的联合查询、带有特定条件筛选和排序等的 SQL 语句来获取满足特定业务需求的用户数据。
     *
     * @param sql 要执行的 SQL 查询语句
     *            传入的 SQL 查询语句需要是符合数据库语法规范的合法语句，并且针对 `user` 表进行查询操作（或者关联查询涉及 `user` 表的情况），同时要确保查询结果集中包含能够用于封装 `User` 对象的必要字段（如 `id`、`name`、`password`、`voted_for` 等）。
     * @return 返回根据查询语句获取到的用户对象列表，每个用户对象中包含投票目标信息。
     * 返回的用户对象列表可以根据传入的不同 SQL 语句获取到不同条件筛选、不同数据组合下的用户信息，方便在业务逻辑中灵活运用这些查询结果进行后续处理。
     */
    public static List<User> selectUserList(String sql) {
        List<User> list = new ArrayList<User>();
        if (sql!= null) {
            User user = null;
            ResultSet rs = BaseDB.executeQuery(sql);
            try {
                // 遍历结果集，将每条记录封装成用户对象并添加到列表中，同时设置投票目标信息
                while (rs.next()) {
                    user = new User();
                    user.setId(Integer.parseInt(rs.getString("id")));
                    user.setName(rs.getString("name"));
                    user.setPassword(rs.getString("password"));
                    user.setVotedFor(rs.getInt("voted_for"));

                    list.add(user);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    /**
     * 成员方法7：修改指定用户的密码，如有需要后续也可扩展修改投票目标等其他用户信息的逻辑
     * 该方法用于根据给定的用户名修改对应的用户密码信息，成功修改则返回受影响的行数（通常为 1），失败返回 -1，方便在业务逻辑中判断密码修改操作是否成功执行。
     * 常用于用户修改密码的功能场景，通过传入要修改密码的用户名和新密码来更新数据库中的用户密码记录。
     *
     * @param name 要修改密码的用户名
     *            需要确保传入的用户名在数据库中存在对应的用户记录，否则无法进行密码修改操作，且要与数据库中存储的用户名格式一致（如大小写等情况）。
     * @param pass 新的密码
     *            传入的新密码将替换数据库中对应用户的旧密码，同样要遵循数据库表中对密码字段的格式要求，并且出于安全考虑，新密码一般应进行必要的加密处理（这里只是简单更新，实际可优化）。
     * @return 返回更新操作影响的行数，成功更新则返回 1，失败返回 -1。
     * 通过返回值可以判断密码修改操作是否成功完成，便于在调用该方法的上层业务逻辑中做出相应提示（如提示用户密码修改成功或失败等）。
     */
    public static int updatePass(String name, String pass) {
        if (name!= null && pass!= null) {
            // 构造按照用户名修改用户密码的 SQL 更新语句，存在 SQL 注入风险，应使用参数化查询
            // 直接拼接字符串构建 SQL 语句，若用户名或密码参数被恶意构造，可能会改变 SQL 语句原意，导致密码被非法修改或者其他安全问题。
            String sql = "update user set Password='" + pass + "' where Name='" + name + "'";
            return BaseDB.executeUpdate(sql);
        } else {
            return -1;
        }
    }

    public static int updateUser(int id, User user) {
        if (id > 0) {
            // 构造按照用户 ID 修改用户密码等信息的 SQL 更新语句（这里可扩展添加对投票目标字段更新逻辑，目前只更新密码），存在 SQL 注入风险，应使用参数化查询
            // 同样通过拼接字符串构建 SQL 语句，若 `User` 对象中的数据被恶意构造，可能影响 SQL 语句执行的正确性和安全性，造成数据错误更新等问题。
            String sql = "update user set Password='" + user.getPassword() + "' where id = " + id;
            return BaseDB.executeUpdate(sql);
        } else {
            return -1;
        }
    }

    /**
     * 成员方法8：删除指定用户
     * 该方法用于根据给定的用户编号从数据库中删除对应的用户记录，成功删除则返回受影响的行数（通常为 1），失败返回其他值，用于判断删除操作是否成功执行。
     * 常用于用户注销或者系统管理员删除用户等功能场景，通过传入要删除用户的唯一标识编号来执行删除操作。
     *
     * @param id 要删除的用户的 ID
     *            传入的用户编号需要是数据库中存在的有效用户记录对应的编号，否则无法进行删除操作，且该编号需唯一标识一个用户记录。
     * @return 返回删除操作影响的行数，成功删除则返回 1，失败返回其他值。
     * 通过返回值可以确认删除操作是否按预期执行，方便在业务逻辑中做出相应处理（如提示用户删除成功或失败等）。
     */
    public static int deleteUserById(int id) {
        // 构造按用户编号删除用户的 SQL 更新语句
        String sql = "delete from user  where id=" + id;
        return BaseDB.executeUpdate(sql);
    }

    public static User getUserById(int id) {
        User user = null;

        // 构造按照用户 ID 查询用户的 SQL 查询语句
        String sql = "select * from user where id=" + id;
        ResultSet rs = BaseDB.executeQuery(sql);
        try {
            // 处理查询结果，将结果集中的数据封装到用户对象中，包含投票目标信息
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setPassword(rs.getString("password"));
                user.setVotedFor(rs.getInt("voted_for"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }
}