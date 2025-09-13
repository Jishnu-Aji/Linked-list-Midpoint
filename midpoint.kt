data class Node<T>(var data: T, var next: Node<T>? = null)

class LinkedList<T> : Iterable<T> {
    var head: Node<T>? = null

    fun insertLast(data: T) {
        val newNode = Node(data)
        if (head == null) {
            head = newNode
            return
        }
        var currentNode = head
        while (currentNode?.next != null) {
            currentNode = currentNode.next
        }
        currentNode?.next = newNode
    }

    override fun iterator(): Iterator<T> {
        return object : Iterator<T> {
            private var current = head
            override fun hasNext(): Boolean = current != null
            override fun next(): T {
                if (!hasNext()) throw NoSuchElementException()
                val data = current!!.data
                current = current!!.next
                return data
            }
        }
    }
}

fun <T> midpoint(list: LinkedList<T>): Node<T>? {
    var slow = list.head
    var fast = list.head

    while (fast?.next != null && fast.next?.next != null) {
        slow = slow?.next
        fast = fast.next?.next
    }

    return slow
}

fun main() {
    println(" Example 1: Odd number of elements ")
    val list1 = LinkedList<Char>()
    list1.insertLast('a')
    list1.insertLast('b')
    list1.insertLast('c')
    val midpoint1 = midpoint(list1)
    println("List: a -> b -> c")
    println("Midpoint data: ${midpoint1?.data}")

    println("\n Example 2: Even number of elements ")
    val list2 = LinkedList<Char>()
    list2.insertLast('a')
    list2.insertLast('b')
    list2.insertLast('c')
    list2.insertLast('d')
    val midpoint2 = midpoint(list2)
    println("List: a -> b -> c -> d")
    println("Midpoint data: ${midpoint2?.data}")

    println("\n Additional Test Cases ")
    val singleNodeList = LinkedList<Int>()
    singleNodeList.insertLast(1)
    println("List: 1, Midpoint: ${midpoint(singleNodeList)?.data}")

    val twoNodeList = LinkedList<Int>()
    twoNodeList.insertLast(1)
    twoNodeList.insertLast(2)
    println("List: 1 -> 2, Midpoint: ${midpoint(twoNodeList)?.data}")
}
