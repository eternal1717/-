package DB;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Entity.VotedPerson;

// `VotedPersonDao`类作为数据访问对象（Data Access Object），专门负责与数据库中的`Voted_person` 表进行交互，执行各种针对被投票者数据的增删查改操作
// 该类将对被投票者数据在数据库层面的操作进行封装，使得其他业务逻辑层代码可以方便地调用这些方法来操作被投票者相关的数据，实现了数据访问层与业务逻辑层的分离。
public class VotedPersonDao {

    // 数据库连接相关对象和配置等（假设依赖于 `BaseDB` 类来获取连接，你可以根据实际情况调整）
    // 定义了要操作的数据库表名，明确指定是 `Voted_person` 表，方便在后续的 SQL 语句中使用，确保 SQL 操作针对正确的表进行。
    private static final String TABLE_NAME = "Voted_person";

    /**
     * 新增被投票者信息到数据库
     * 此方法用于向数据库的 `Voted_person` 表中插入一条新的被投票者记录，将传入的 `VotedPerson` 对象所包含的信息（如姓名、编号等）插入到表中，
     * 通过返回值可以判断插入操作是否成功执行，成功插入则返回 1，失败返回相应错误码（通常小于 0），方便在调用该方法的上层业务逻辑中进行相应处理。
     *
     * @param votedPerson 要插入的被投票者对象
     *            该对象包含了要插入到数据库的被投票者的相关信息，例如 `name`（姓名）和 `id`（编号）等属性，这些属性值需要符合数据库表中对应字段的格式要求。
     * @return 插入操作影响的行数，成功返回 1，失败返回相应错误码（通常小于 0）。
     * 返回值用于指示插入操作的执行结果，若返回 1 表示成功插入了一条记录；若返回小于 0 的值，表示插入操作出现了错误，可能是 SQL 语法错误、数据库连接问题或者数据不符合表结构约束等原因导致。
     */
    public static int insert(VotedPerson votedPerson) {
        int result = -1;
        // 构建插入数据的 SQL 语句，使用参数占位符 `?` 来避免 SQL 注入风险，提高安全性，确保插入的数据能正确地按照预定义的格式插入到对应的字段中。
        String sql = "INSERT INTO " + TABLE_NAME + " (name, id) VALUES (?,?)";
        try {
            // 通过 `BaseDB` 类获取数据库连接对象，这里假设 `BaseDB` 类已经正确地建立了与数据库的连接并且提供了可访问的 `conn` 属性（实际使用中需确保其有效性和正确配置）。
            var conn = BaseDB.conn;
            // 使用连接对象创建一个预编译的 SQL 语句对象，预编译可以提高 SQL 执行效率，并且能进一步防止 SQL 注入攻击，通过设置参数来填充 SQL 语句中的占位符。
            var pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, votedPerson.getName());
            pstmt.setInt(2, votedPerson.getId());
            // 执行插入操作，并获取操作影响的行数，即成功插入了几条记录，通常插入一条新记录成功时返回值为 1。
            result = pstmt.executeUpdate();
            // 关闭预编译语句对象，释放相关资源，养成及时关闭资源的好习惯，避免资源泄漏。
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 根据编号删除被投票者信息
     * 该方法根据传入的被投票者编号，从数据库的 `Voted_person` 表中删除对应的记录，通过返回值判断删除操作是否成功执行，
     * 成功删除则返回 1，失败返回相应错误码（通常小于 0），以便在业务逻辑中做出相应处理（如提示用户删除成功或失败等）。
     *
     * @param id 要删除的被投票者编号
     *            传入的编号需要是数据库中存在的有效被投票者记录对应的编号，否则无法进行删除操作，且该编号唯一标识一个被投票者记录。
     * @return 删除操作影响的行数，成功返回 1，失败返回相应错误码（通常小于 0）。
     * 返回值体现了删除操作对数据库表中记录的影响情况，若返回 1 表示成功删除了一条符合条件的记录；若返回小于 0 的值，则表示删除操作遇到了问题，可能是 SQL 语句语法错误、数据库连接异常或者存在外键约束等原因导致无法删除。
     */
    public static int deleteById(int id) {
        int result = -1;
        // 构建根据编号删除记录的 SQL 语句，使用参数占位符 `?` 来指定删除条件，确保 SQL 语句的安全性和准确性，只删除符合指定编号条件的记录。
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE id =?";
        try {
            var conn = BaseDB.conn;
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            result = pstmt.executeUpdate();
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 根据编号查询被投票者信息
     * 此方法根据传入的被投票者编号，从数据库的 `Voted_person` 表中查询对应的记录，并将查询结果封装成 `VotedPerson` 对象返回，
     * 若数据库中不存在对应编号的被投票者记录，则返回 `null`，方便在业务逻辑中根据返回值进行后续操作（如展示被投票者详细信息或者判断是否存在等）。
     *
     * @param id 要查询的被投票者编号
     *            传入的编号是用于在数据库表中查找匹配记录的关键条件，需确保其与数据库中存储的被投票者编号格式一致且为有效编号。
     * @return 查询到的被投票者对象，如果不存在则返回 null。
     * 返回的 `VotedPerson` 对象包含了从数据库中获取到的该被投票者的各项信息（如 `id`、`name`、`vote_count` 等），方便后续在业务逻辑中使用这些信息进行展示、修改等其他操作；若返回 `null`，则表示未找到匹配的被投票者记录。
     */
    public static VotedPerson getById(int id) {
        VotedPerson votedPerson = null;
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE id =?";
        try {
            var conn = BaseDB.conn;
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            // 执行查询操作，获取结果集对象，结果集包含了满足查询条件的记录信息（这里根据编号查询，最多只会返回一条记录）。
            var rs = pstmt.executeQuery();
            if (rs.next()) {
                votedPerson = new VotedPerson();
                votedPerson.setId(rs.getInt("id"));
                votedPerson.setName(rs.getString("name"));
                votedPerson.setVoteCount(rs.getInt("vote_count"));
            }
            // 关闭结果集对象，释放相关资源，避免资源占用。
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return votedPerson;
    }

    /**
     * 查询所有被投票者信息
     * 该方法用于从数据库的 `Voted_person` 表中获取所有的被投票者记录，并将每条记录封装成 `VotedPerson` 对象后放入列表中返回，
     * 返回的列表可以方便地在业务逻辑中进行遍历操作，用于展示所有被投票者信息、进行统计分析等功能场景。
     *
     * @return 包含所有被投票者信息的列表，列表元素为 `VotedPerson` 对象。
     * 返回的列表包含了数据库中 `Voted_person` 表的所有被投票者记录对应的 `VotedPerson` 对象，通过遍历该列表可以获取每个被投票者的详细信息（如编号、姓名、票数等），便于在业务层进行各种处理需求。
     */
    public static List<VotedPerson> getAll() {
        List<VotedPerson> list = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try {
            // 执行查询所有记录的 SQL 语句，获取结果集对象，结果集包含了表中的所有记录信息。
            var rs = BaseDB.executeQuery(sql);
            while (rs.next()) {
                VotedPerson votedPerson = new VotedPerson();
                votedPerson.setId(rs.getInt("id"));
                votedPerson.setName(rs.getString("name"));
                votedPerson.setVoteCount(rs.getInt("vote_count"));
                list.add(votedPerson);
            }
            // 关闭结果集对象，释放相关资源，防止资源泄漏并保持良好的资源管理习惯。
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * 根据编号更新被投票者信息（这里简单以更新名字为例，可按需扩展更多字段更新）
     * 此方法根据传入的包含更新后信息的 `VotedPerson` 对象，按照编号找到数据库中对应的被投票者记录，并更新其相关信息（目前仅以更新名字为例），
     * 通过返回值判断更新操作是否成功执行，成功更新则返回 1，失败返回相应错误码（通常小于 0），方便在业务逻辑中根据更新结果做出相应处理（如提示用户更新成功或失败等）。
     *
     * @param votedPerson 包含更新后信息的被投票者对象
     *            该对象包含了要更新到数据库中的被投票者的最新信息，例如更新后的 `name`（姓名）等属性，其 `id` 属性用于确定要更新的是哪条记录，且这些属性值需符合数据库表中对应字段的格式要求。
     * @return 更新操作影响的行数，成功返回 1，失败返回相应错误码（通常小于 0）。
     * 返回值反映了更新操作对数据库记录的实际影响情况，若返回 1 表示成功更新了一条符合条件的记录；若返回小于 0 的值，则说明更新操作出现了问题，可能是 SQL 语句语法错误、数据库表结构限制或者数据不符合约束条件等原因导致无法更新。
     */
    public static int updateById(VotedPerson votedPerson) {
        int result = -1;
        String sql = "UPDATE " + TABLE_NAME + " SET name =? WHERE id =?";
        try {
            var conn = BaseDB.conn;
            var pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, votedPerson.getName());
            pstmt.setInt(2, votedPerson.getId());
            result = pstmt.executeUpdate();
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }
}