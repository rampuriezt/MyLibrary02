import com.example.mylibrary02.network.RetrofitClient

//private val RetrofitClient.Companion.api: Any

class BookRepository {

    suspend fun fetchBooks() =
        RetrofitClient.api.getBooks()

    suspend fun fetchBorrowed() =
        RetrofitClient.api.getBorrowed()
}
