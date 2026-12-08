package data

//import androidx.paging.Pager
//import androidx.paging.PagingConfig
//import androidx.paging.PagingData
//import app.cash.sqldelight.coroutines.asFlow
//import app.cash.sqldelight.coroutines.mapToList
//import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
//import app.cash.sqldelight.paging3.QueryPagingSource
//import database.Database
//import database.User
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.flow.Flow
//
//val database by lazy {
//    Database(JdbcSqliteDriver(
//        "jdbc:sqlite:data.s3db", // или JdbcSqliteDriver.IN_MEMORY
//        schema = Database.Schema
//    ))
//}
//
///**  val list by remember { listData() }.collectAsState(emptyList()) */
//fun listData() = database.userQueries.select().asFlow().mapToList(Dispatchers.IO)
//
///** val paging = remember { pagedData() }.collectAsLazyPagingItems() */
//fun pagedData(): Flow<PagingData<User>> {
//    return Pager(
//        config = PagingConfig(
//            pageSize = 20,
//            enablePlaceholders = false
//        ),
//        pagingSourceFactory = {
//            QueryPagingSource(
//                countQuery = database.userQueries.count(),
//                transacter = database.userQueries,
//                context = Dispatchers.IO,
//                queryProvider = { limit, offset ->
//                    database.userQueries.paged(limit, offset)
//                }
//            )
//        }
//    ).flow
//}