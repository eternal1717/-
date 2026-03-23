package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

// `BaseDB`类主要负责建立与数据库的连接，并提供执行查询和更新操作以及关闭连接的方法
// 这个类是整个数据库操作的基础类，其他的数据访问类（如操作不同数据表的 DAO 类）会依赖它来与数据库进行交互
public class BaseDB {

    // 定义需要加载的 MySQL 数据库驱动类的全限定名，用于后续加载驱动
    // 不同的数据库（如 MySQL、Oracle 等）有各自对应的驱动类，这里指定的是 MySQL 的驱动类，要确保项目中已正确引入该驱动依赖
    protected static String driver = "com.mysql.cj.jdbc.Driver";

    // 定义要连接的数据库的 URL，指定了数据库所在的主机、端口以及数据库名称
    // 格式通常遵循 `jdbc:数据库类型://主机地址:端口号/数据库名称` 的形式，这里连接的是本地（localhost）的 3306 端口上名为 `User` 的数据库，需根据实际情况正确配置
    protected static String url = "jdbc:mysql://localhost:3306/User";

    // 定义连接数据库使用的用户名，该用户名需要有对应数据库的访问权限，否则可能导致连接失败或者后续操作受限
    protected static String dbUser = "root";

    // 定义连接数据库使用的密码，与上述用户名相对应，确保密码准确无误，是数据库连接认证的重要信息
    protected static String dbPwd = "shuai123";

    // 声明与数据库的连接对象，初始化为 null，后续在需要时创建连接
    // 这样设计可以在首次使用时再去建立连接，避免过早创建连接可能带来的资源占用等问题，并且方便在连接出现问题时进行重新创建等管理操作
    public static Connection conn = null;

    // 构造方法，用于加载数据库驱动并创建数据库连接
    // 通过这个构造方法来初始化数据库连接相关的操作，确保在类的实例化（虽然这里更多是通过静态方法使用，但构造方法中的逻辑用于初始化连接）时可以进行必要的准备工作
    BaseDB() {
        try {
            // 判断连接对象是否为 null，如果是则进行驱动加载和连接创建操作
            // 这样做是为了避免重复创建连接，只有在连接还未建立的情况下才去执行后续的加载和创建逻辑
            if (conn == null) {
                // 加载数据库驱动，通过反射机制加载指定的驱动类
                // `Class.forName` 方法会将指定的类加载到 JVM 中，这里加载数据库驱动类是使用 JDBC 连接数据库的前置步骤，确保驱动能被正确识别和使用
                Class.forName(driver);
                // 按照指定的数据库 URL、用户名和密码，创建与数据库的连接对象
                // `DriverManager.getConnection` 方法根据提供的连接信息尝试与数据库建立实际的连接，若成功则返回一个 `Connection` 对象用于后续操作
                conn = DriverManager.getConnection(url, dbUser, dbPwd);
            } else {
                // 如果连接已经存在，则直接返回，不再重复创建
                // 避免不必要的重复操作，节省资源并且防止因多次创建连接可能引发的潜在问题（比如连接过多等情况）
                return;
            }
        } catch (Exception e) {
            // 打印异常堆栈信息，便于调试查看出错原因
            // 当出现异常（比如驱动加载失败、连接创建失败等情况）时，打印详细的堆栈信息可以帮助开发人员快速定位问题所在，了解具体是哪个环节出了差错
            e.printStackTrace();
            System.out.println("连接失败:" + e.getMessage());
        }
    }

    /**
     * 成员方法 1: 创建执行对象，执行查询操作
     * 这个方法用于执行 SQL 查询语句，并返回相应的结果集，是从数据库获取数据的重要途径，其他类可以调用此方法来获取所需的数据信息
     *
     * @param sql 要执行的 SQL 查询语句
     *            传入的 SQL 查询语句需要符合相应数据库的语法规则，并且要针对正确的表和字段进行查询操作，否则会导致查询失败
     * @return 返回查询操作得到的结果集，如果查询失败则返回 null
     * 返回的结果集可以进一步被遍历和解析，以获取具体的数据内容，不同的查询语句会返回不同结构和内容的结果集
     */
    public static ResultSet executeQuery(String sql) {
        // 首先判断传入的 SQL 语句是否为 null
        // 如果传入的 SQL 语句为 null，是无法进行有效的查询操作的，所以需要进行相应的判断和处理
        if (sql!= null) {
            // 如果数据库连接对象为 null，则调用构造方法创建连接
            // 确保在执行查询操作时有可用的数据库连接，若连接不存在就尝试通过构造方法去建立连接
            if (conn == null) {
                new BaseDB();
            }
            try {
                // 创建一个可滚动且可更新的结果集类型的执行对象，然后执行传入的查询语句，并返回结果集
                return conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE).executeQuery(sql);
            } catch (SQLException e) {
                // 如果查询失败，打印调试信息并打印异常堆栈信息，然后返回 null
                // 当查询操作出现 `SQLException` 异常时，说明查询执行过程中出现了问题，可能是 SQL 语句语法错误、数据库表结构变化或者连接异常等原因导致，打印相关信息有助于排查问题
                System.out.println("查询失败！");
                e.printStackTrace();
                return null;
            }
        } else {
            // 如果传入的查询语句为 null，打印调试信息并返回 null
            System.out.println("查询语句为空！");
            return null;
        }
    }

    /**
     * 成员方法 2：创建执行对象，执行更新操作
     * 此方法用于执行 SQL 更新语句（如插入、更新、删除等操作对应的 SQL 语句），并返回受影响的行数，用于确认操作对数据库数据的实际影响情况
     *
     * @param sql 要执行的 SQL 更新语句
     *            传入的 SQL 更新语句同样需要遵循数据库语法规范，并且要准确针对相应的表和字段进行操作，不然会导致更新失败
     * @return 返回更新操作影响的行数，如果更新失败则返回 -1
     * 返回的行数可以直观地反映出更新操作实际改变了多少条数据库记录，帮助判断操作是否达到预期效果
     */
    public static int executeUpdate(String sql) {
        // 判断传入的 SQL 语句是否为 null
        // 若传入的 SQL 更新语句为 null，是无法执行有效的更新操作的，所以要先进行这个判断
        if (sql!= null) {
            // 如果数据库连接对象为 null，则调用构造方法创建连接
            // 保证在执行更新操作时有可用的数据库连接，若不存在就尝试通过构造方法去建立连接
            if (conn == null) {
                new BaseDB();
            }
            try {
                // 创建一个执行对象，执行传入的更新语句，并返回受影响的行数
                // 这里创建的执行对象用于执行更新操作，通过 `executeUpdate` 方法执行 SQL 更新语句，并返回对应的影响行数
                return conn.createStatement().executeUpdate(sql);
            } catch (SQLException e) {
                // 如果更新失败，打印调试信息并打印异常堆栈信息，然后返回 -1
                // 当出现 `SQLException` 异常时，说明更新操作执行过程中遇到了问题，可能是 SQL 语句有误、表结构限制或者连接问题等，打印相关信息便于排查错误原因
                System.out.println("更新失败！");
                e.printStackTrace();
                return -1;
            }
        } else {
            // 如果传入的更新语句为 null，打印调试信息并返回 -1
            System.out.println("更新语句为空！");
            return -1;
        }
    }

    /**
     * 成员方法 3：关闭与数据库的连接
     * 这个方法用于释放与数据库建立的连接资源，避免资源泄漏，在不再需要与数据库进行交互时，应该及时调用此方法关闭连接
     */
    public static void close() {
        // 判断数据库连接对象是否为 null，如果不为 null 则尝试关闭连接
        // 只有在连接对象存在（即已经建立了连接）的情况下，才有必要去执行关闭连接的操作
        if (conn!= null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
                return;
            }
        } else {
            // 如果连接对象本身就是 null，直接返回，无需进行关闭操作
            // 说明之前并没有建立连接，也就不存在需要关闭的情况
            return;
        }
    }
}