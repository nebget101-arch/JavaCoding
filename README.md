# Java Coding Programs

This repository contains a collection of Java programs demonstrating fundamental computer science concepts including data structure manipulation, string processing, and algorithm implementation.

## Project Structure

### 📁 Collections
Programs using Java Collections Framework (HashSet, HashMap, ArrayList, etc.)

| Program | Concept | Description |
|---------|---------|-------------|
| **FindDuplicates** | HashSet | Identifies duplicate elements in an array using Set for O(1) lookup |
| **WordFrequency** | HashMap | Counts word occurrences in a string using `getOrDefault()` |
| **GroupAnagrams** | HashMap + ArrayList | Groups anagrams together by sorting characters as a key |
| **TopKFrequent** | PriorityQueue + HashMap | Finds K most frequent elements using a min-heap |
| **TwoSum** | HashMap | Finds two numbers that sum to a target using complement lookup |
| **GroupByFrequency** | HashMap | Organizes elements by their frequency of occurrence |
| **CommonElements** | Set Operations | Finds common elements between two arrays |
| **MergeListValues** | ArrayList | Merges and combines multiple lists |
| **SortMapByValue** | TreeMap/Sorting | Sorts HashMap entries by values |
| **RemoveDuplicates** | Set | Eliminates duplicate elements from collections |

**Key Techniques:**
- `HashSet.add()` returns false if element already exists
- `HashMap.getOrDefault(key, defaultValue)` safely increments counts
- `HashMap.computeIfAbsent(key, function)` creates entries on-demand
- `PriorityQueue` for efficient min/max extraction

---

### 📁 StringBuilder
String manipulation programs using StringBuilder for efficient concatenation

| Program | Concept | Description |
|---------|---------|-------------|
| **Palindrome** | StringBuilder | Checks if string reads the same forwards and backwards |
| **ReverseString** | StringBuilder | Reverses a string using `reverse()` method |
| **RemoveDigits** | StringBuilder | Filters out numeric characters from a string |
| **CharacterCount** | StringBuilder + Loop | Counts character frequencies in a string |
| **CountVowels** | StringBuilder | Counts vowels in a string |
| **StringSeparator** | StringBuilder | Joins/separates strings with delimiters |
| **RemoveDuplicates** | StringBuilder | Removes duplicate characters while preserving order |

**Key Techniques:**
- `StringBuilder` is mutable (unlike String) - better for repeated modifications
- `charAt()` accesses individual characters
- `reverse()` reverses the string in-place
- Iterating through StringBuilder with loops for character-level operations

---

### 📁 Other
Miscellaneous programs for number and string operations

| Program | Concept | Description |
|---------|---------|-------------|
| **CountWords** | String Split | Counts word occurrences in a sentence |
| **CountCharOccurrence** | Character Frequency | Counts how many times a character appears |
| **DivideTwoNumbers** | Math Operations | Performs integer division without using `/` |
| **ReverseString** | String Reversal | Reverses a string character by character |
| **ReverseWord** | String Manipulation | Reverses individual words in a sentence |
| **Palindrome** | String Comparison | Checks palindrome property |
| **LargestNumber** | Array Operations | Finds the largest element in an array |
| **StringToInteger** | Type Conversion | Converts string to integer with error handling |
| **StringLength** | Basic String | Gets and validates string length |
| **SwappingNumbers** | Variable Manipulation | Swaps two numbers with/without temp variable |
| **StringDifference** | String Comparison | Finds differences between two strings |
| **Duplicates** | Array/Collection | Detects duplicate values |
| **RepeatCharacters** | Pattern Detection | Identifies repeating character sequences |
| **ExceptionHandlingExample** | Error Handling | Demonstrates try-catch exception handling |

---

## Core Data Structures Used

### 1. **HashSet**
- ✅ O(1) average lookup time
- ✅ No duplicates
- ❌ Unordered
- **Use case:** Tracking visited elements, finding duplicates

### 2. **HashMap**
- ✅ O(1) lookup by key
- ✅ Stores key-value pairs
- ❌ Unordered
- **Use case:** Frequency counting, caching, complement lookup (TwoSum)

### 3. **ArrayList**
- ✅ Dynamic sizing
- ✅ O(1) random access by index
- ❌ O(n) insertion/deletion in middle
- **Use case:** Storing results, frequency-based grouping

### 4. **PriorityQueue**
- ✅ O(log n) insertion/deletion
- ✅ Automatic min/max ordering
- ❌ Not sorted structure
- **Use case:** TopK problems, scheduling

### 5. **StringBuilder**
- ✅ Mutable (efficient for repeated operations)
- ✅ Better than String concatenation in loops
- ❌ Not thread-safe
- **Use case:** Building strings, reversing, character manipulation

---

## Common Patterns

### Pattern 1: Frequency Counting
```java
Map<String, Integer> freq = new HashMap<>();
for (String item : items) {
    freq.put(item, freq.getOrDefault(item, 0) + 1);
}
```

### Pattern 2: Duplicate Detection with Sets
```java
Set<Integer> seen = new HashSet<>();
Set<Integer> duplicates = new HashSet<>();
for (int num : arr) {
    if (!seen.add(num)) {
        duplicates.add(num);
    }
}
```

### Pattern 3: Two-Pass HashMap (Complement Lookup)
```java
Map<Integer, Integer> map = new HashMap<>();
for (int num : nums) {
    int complement = target - num;
    if (map.containsKey(complement)) {
        return new int[]{complement, num};
    }
    map.put(num, index);
}
```

### Pattern 4: Grouping with computeIfAbsent
```java
Map<String, List<String>> groups = new HashMap<>();
for (String word : words) {
    String key = sortCharacters(word);
    groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
}
```

---

## Learning Outcomes

After studying these programs, you'll understand:

✓ **Collections Framework** - When to use Set, Map, List, Queue  
✓ **HashCode & Equality** - How HashMap/HashSet work internally  
✓ **Time Complexity** - O(1) vs O(n) operations  
✓ **String Processing** - Immutability of String vs mutability of StringBuilder  
✓ **Algorithms** - Classic problems like TwoSum, TopK, anagram grouping  
✓ **Problem Solving** - Breaking problems into steps, choosing right data structures  

---

## How to Run

1. **Compile all files:**
   ```bash
   javac collections/*.java
   javac stringBuilder/*.java
   javac Other/*.java
   ```

2. **Run a specific program:**
   ```bash
   java collections.FindDuplicates
   java stringBuilder.Palindrome
   java Other.CountWords
   ```

---

## Tips for Learning

1. **Trace through examples** - Follow the logic step-by-step on paper
2. **Modify test cases** - Change input arrays/strings to see different outputs
3. **Time complexity** - Think about O(n), O(log n), O(n²) for each algorithm
4. **Space complexity** - Consider extra space needed for HashMaps, ArrayLists
5. **Compare approaches** - See how different problems use similar data structures

