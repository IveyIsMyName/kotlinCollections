fun main() {
    val numbers = listOf(1,2,3,2,4,3)
    val result = processNumbers(numbers)
    println("Исходный список: $numbers")
    println("Результат: $result") //[1,2,3,4,10]

    //-----------------------------------------//

    val words = listOf("apple", "banana", "apple", "orange", "banana", "apple")

    val wordCounts = countWords(words)
    val repeatedWords = findRepeatedWords(words)

    for ((word, count) in wordCounts){
        println("$word: $count раз")
    }
}

fun processNumbers(numbers: List<Int>): List<Int> {
    val mutableList = numbers.toMutableList()

    val uniqueElements = mutableList.toSet()
    mutableList.clear()
    mutableList.addAll(uniqueElements)

    mutableList.add(10)

    return mutableList.toList()
}
//-------------------------------------------------//

fun countWords(words: List<String>): Map<String, Int>{
    val counts = mutableMapOf<String, Int>()

    for(word in words){
        counts[word] = counts.getOrDefault(word, 0) + 1
    }

    return counts.toMap()
}

fun findRepeatedWords(words: List<String>): Set<String> {
    val seen = mutableSetOf<String>()
    val repeated = mutableSetOf<String>()

    for (word in words){
        if(word in seen){
            repeated.add(word)
        } else {
            seen.add(word)
        }
    }

    return repeated.toSet()
}