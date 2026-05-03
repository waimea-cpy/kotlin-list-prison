val cells = mutableListOf<String>()
val empty = "EMPTY"

fun main() {
    showTitle()

    createCells()

    while (true) {
        showCells()

        val action = getUserAction()
        when (action) {
            'A' -> addPrisoner()
            'R' -> releasePrisoner()
            'S' -> switchPrisoners()
            'Q' -> break
        }
    }
}


fun showTitle() {
    println("                     ╔════════════════════════╗".grey())
    println(
        "╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳║   ".grey() + "Prison System ".cyan() + "8000".red() + "   ║╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳╳".grey()
    )
    println("                     ╚════════════════════════╝".grey())
}

fun createCells() {
    for (i in 1..6) {
        cells.add(empty)
    }
}


fun showCells() {
    println()

    println("  ╭──────╮ ".repeat(cells.size).grey())
    for (i in 1..cells.size) {
        print("  │".grey() + ("Cell " + "$i").blue() + "│ ".grey())
    }
    println()

    println(("╔═╧══════╧═" + "╦═╧══════╧═".repeat(cells.size - 1) + "╗").grey())
    println(("║          ".repeat(cells.size) + "║").grey())

    for (i in 0..<cells.size) {
        print("║ ".grey())
        if (cells[i] == empty) print("${cells[i].padEnd(8)} ".red())
        else print("${cells[i].padEnd(8)} ".green())
    }
    println("║".grey())

    println(("║          ".repeat(cells.size) + "║").grey())
    println(("╚══════════" + "╩══════════".repeat(cells.size - 1) + "╝").grey())

    println()
}

fun getUserAction(): Char {
    println("A".red().bold() + "dd a prisoner")
    println("R".red().bold() + "elease a prisoner")
    println("S".red().bold() + "witch two prisoners")
    println("Q".red().bold() + "uit")

    while (true) {
        print("Choice: ")
        val choice = readlnOrNull()?.firstOrNull()?.uppercaseChar()
        if (choice !== null && choice in "ARSQ") return choice
    }
}

fun addPrisoner() {
    val name = getPrisonerName()
    var added = false

    for (i in 0..<cells.size) {
        if (cells[i] == empty) {
            cells[i] = name
            added = true
            break
        }
    }

    if (!added) {
        println("Error: No room for prisoner!".red())
    }
}

fun releasePrisoner() {
    val cellNum = getCellNumber()
    val cellIndex = cellNum - 1

    if (cells[cellIndex] == empty) {
        println("Error: That cell is empty!".red())
    }
    else {
        println("Releasing ${cells[cellIndex]} from cell $cellNum...".green())
        cells[cellIndex] = empty
    }
}

fun switchPrisoners() {
    println("First prisoner")
    val cellNum1 = getCellNumber()
    println("Second prisoner")
    val cellNum2 = getCellNumber()
    val cellIndex1 = cellNum1 - 1
    val cellIndex2 = cellNum2 - 1

    if (cells[cellIndex1] == empty && cells[cellIndex2] == empty) {
        println("Error: Both cells are empty!".red())
    }
    else {
        println("Switching ${cells[cellIndex1]} and ${cells[cellIndex1]}...".green())
        val temp = cells[cellIndex1]
        cells[cellIndex1] = cells[cellIndex2]
        cells[cellIndex2] = temp
    }
}

fun getCellNumber(): Int {
    while (true) {
        print("Cell number: ")
        val cellNum = readlnOrNull()?.toIntOrNull()
        if (cellNum != null && cellNum in 1..cells.size) return cellNum
    }

}

fun getPrisonerName(): String {
    while (true) {
        print("Prisoner name: ")
        val name = readlnOrNull()?.take(8)
        if (!name.isNullOrBlank()) return name
    }
}


