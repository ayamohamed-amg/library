

open class libraryItems(val title: String, val ISBN: String, val pages: Int, val year: Int) {
    var isAvailable = true
}

class Book(title: String, ISBN: String, pages: Int, year: Int) : libraryItems(title, ISBN, pages, year)
class Magazine(title: String, ISBN: String, pages: Int, year: Int) : libraryItems(title, ISBN, pages, year)
class Journal(title: String, ISBN: String, pages: Int, year: Int) : libraryItems(title, ISBN, pages, year)

open class person(val name: String, val id: String)

class Librarian(name: String, id: String, val pass: String) : person(name, id)
class User(name: String, id: String, val job: String) : person(name, id)

class libraryDataBase(val CurrentLib: String) {
    val available = mutableListOf<libraryItems>()
    val borrow = mutableMapOf<libraryItems, User>()

    fun addBook(book: libraryItems) {
        available.add(book)
        println(" Book : ${book.title} added")
    }

    fun lendBook(bookTitle: String, user: User) {
        val book = available.find { it.title.equals(bookTitle, ignoreCase = true) }
        if (book != null && book.isAvailable) {
            book.isAvailable = false
            borrow[book] = user
            available.remove(book)
            println(" Book borrowed: ${book.title} by ${user.name}")
        } else {
            println("Book not available or not found")
        }
    }

    fun searchBook(title: String) {
        val foundBook = available.find { it.title.equals(title, ignoreCase = true) }
        if (foundBook != null) {
            println("Book '${foundBook.title}' is available")
        } else {
            println(" Book '$title' is not available")
        }
    }

    fun receiveBook(title: String) {
        val book = borrow.keys.find { it.title.equals(title, ignoreCase = true) }
        if (book != null) {
            book.isAvailable = true
            available.add(book)
            borrow.remove(book)
            println(" Book returned: ${book.title}")
        } else {
            println(" This book is not borrowed")
        }
    }

    fun viewAvailableBooks() {
        if (available.isEmpty()) {
            println(" No available books")
        } else {
            println(" Available books:")
            available.forEach { println(" - ${it.title}") }
        }
    }
}fun main() {
    val lib = libraryDataBase("My Library")

    println("Welcome to ${lib.CurrentLib}")

    print("Enter your name: ")
    val userName = readLine() ?: ""
    print("Enter your ID: ")
    val userId = readLine() ?: ""
    print("Enter your job: ")
    val userJob = readLine() ?: ""

    val user = User(userName, userId, userJob)

    println("1. Add a book")
    println("2. View available books")
    println("3. Borrow a book")
    println("4. Return a book")
    println("5. Search for a book")
    println("6. Exit")

    while (true) {
        println("\nChoose an option:")

        val choice = readLine()

        if (choice=="1") {
            print("Enter book title: ")
            val title = readLine() ?: ""
            print("Enter ISBN: ")
            val isbn = readLine() ?: ""
            print("Enter number of pages: ")
            val pages = readLine()?.toIntOrNull() ?: 0
            print("Enter year: ")
            val year = readLine()?.toIntOrNull() ?: 0
                val newBook = Book(title, isbn, pages, year)
                lib.addBook(newBook)
            }
        else if (choice=="2"){ lib.viewAvailableBooks()}

        else if (choice=="3") {

                print("Enter book title to borrow: ")
                val bookTitle = readLine() ?: ""

                lib.lendBook(bookTitle, user)
            }
        else if (choice=="4") {
                print("Enter book title to return: ")
                val bookTitle = readLine() ?: ""
                lib.receiveBook(bookTitle)
            }
        else if (choice=="5"){
                print("Enter book title to search: ")
                val bookTitle = readLine() ?: ""
                lib.searchBook(bookTitle)
            }
        else if (choice=="6") {
                println("Exiting program...")
                break
            }
            else
                println("Invalid choice.")
        }
    }

