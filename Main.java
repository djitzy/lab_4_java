import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

//Задание 1.3
interface ComparableType<T> {
    int compare(T other);
}

class Student implements ComparableType<Student> {
    private String name;
    private double avgGrade;

    public Student(String name, double avgGrade) {
        this.name = name;
        this.avgGrade = avgGrade;
    }

    @Override
    public int compare(Student other) {
        if (this.avgGrade > other.avgGrade) return 1;
        if (this.avgGrade < other.avgGrade) return -1;
        return 0;
    }

    public double getAvgGrade() {
        return avgGrade;
    }

    @Override
    public String toString() {
        return name + "(" + avgGrade + ")";
    }
}

//Задание 1.6
class GenericArray<T> {
    private List<T> data;

    public GenericArray() {
        this.data = new ArrayList<>();
    }

    public void add(T item) {
        data.add(item);
    }

    public T get(int index) {
        return data.get(index);
    }

    public void set(int index, T item) {
        data.set(index, item);
    }

    public int size() {
        return data.size();
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }

    public List<T> toList() {
        return new ArrayList<>(data);
    }

    @Override
    public String toString() {
        return data.toString();
    }
}

//Задание 2.4
class FillUtils {

    public static void fill(GenericArray<Integer> list) {
        for (int i = 1; i <= 100; i++) {
            list.add(i);
        }
    }

    public static void fillStandard(List<? super Integer> list) {
        for (int i = 1; i <= 100; i++) {
            list.add(i);
        }
    }
}


class GenericsMethods {
    //Задание 3.1
    public static <T, P> List<P> map(List<T> input, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T item : input) {
            result.add(function.apply(item));
        }
        return result;
    }

    //Задание 3.2
    public static <T> List<T> filter(List<T> input, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : input) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    //Задание 3.3
    public static <T> T reduce(List<T> input, BiFunction<T, T, T> reducer, T identity) {
        if (input == null || input.isEmpty()) {
            return identity;
        }

        T accumulator = identity;
        for (T item : input) {
            accumulator = reducer.apply(accumulator, item);
        }
        return accumulator;
    }

    //Задание 3.4
    public static <T, K> Map<K, List<T>> collectToGroups(List<T> input, Function<T, K> keyExtractor) {
        Map<K, List<T>> result = new HashMap<>();
        for (T item : input) {
            K key = keyExtractor.apply(item);
            // Если ключа еще нет, создаем новый список
            if (!result.containsKey(key)) {
                result.put(key, new ArrayList<>());
            }
            result.get(key).add(item);
        }
        return result;
    }
}

public class Main {

    public static void main(String[] args) {
        System.out.println("---Лабораторная работа 4, Вариант 6\n");

        //ЗАДАНИЕ 1

        System.out.println("---1.3 Сравнимое");
        Student s1 = new Student("Vasya", 4.5);
        Student s2 = new Student("Petya", 5.0);

        int cmpResult = s1.compare(s2);
        System.out.println("Сравнение Vasya (" + s1.getAvgGrade() + ") и Petya (" + s2.getAvgGrade() + "): ");
        if (cmpResult > 0) {
            System.out.println("Vasya лучше");
        } else if (cmpResult < 0) {
            System.out.println("Petya лучше");
        } else {
            System.out.println("Одинаково");
        }

        System.out.println("\n---1.6 Обобщенный массив");
        GenericArray<String> strArr = new GenericArray<>();
        strArr.add("Hello");
        strArr.add("Java");
        System.out.println("String Array: " + strArr);

        GenericArray<Integer> intArr = new GenericArray<>();
        intArr.add(10);
        intArr.add(20);
        System.out.println("Integer Array: " + intArr);


        //ЗАДАНИЕ 2

        System.out.println("\n---2.4 Заполнение списка");

        GenericArray<Integer> genericFiller = new GenericArray<>();
        FillUtils.fill(genericFiller);
        System.out.println("GenericArray size: " + genericFiller.size());
        System.out.println("First 5 elements: " + genericFiller.toList().subList(0, 5));

        List<Integer> stdList = new ArrayList<>();
        FillUtils.fillStandard(stdList);
        System.out.println("Standard List size: " + stdList.size());
        System.out.println("First 5 elements: " + stdList.subList(0, 5));

        //ЗАДАНИЕ 3

        System.out.println("\n---3.3.1 Функция");


        List<String> words = Arrays.asList("qwerty", "asdfg", "zx");
        List<Integer> lengths = GenericsMethods.map(words, String::length);
        System.out.println("Words: " + words + " -> Lengths: " + lengths);


        List<Integer> numbers = Arrays.asList(1, -3, 7);
        List<Integer> absNumbers = GenericsMethods.map(numbers, Math::abs);
        System.out.println("Numbers: " + numbers + " -> Abs: " + absNumbers);


        List<int[]> arrays = Arrays.asList(new int[]{1, 5, 2}, new int[]{9, 3});
        List<Integer> maxVals = GenericsMethods.map(arrays, arr -> {
            int max = arr[0];
            for(int val : arr) if(val > max) max = val;
            return max;
        });
        System.out.println("Arrays Maxes: " + maxVals);

        System.out.println("\n---3.3.2 Фильтр");


        List<String> filteredWords = GenericsMethods.filter(words, w -> w.length() >= 3);
        System.out.println("Filtered Words (len>=3): " + filteredWords);


        List<Integer> posNumbers = GenericsMethods.filter(numbers, n -> n > 0);
        System.out.println("Positive Numbers: " + posNumbers);


        List<int[]> negOnlyArrays = GenericsMethods.filter(arrays, arr -> {
            for(int val : arr) {
                if (val > 0) return false;
            }
            return true;
        });
        System.out.println("Arrays with no positives count: " + negOnlyArrays.size());


        System.out.println("\n---3.3.3 Сокращение");


        String concatenated = GenericsMethods.reduce(words, (a, b) -> a + b, "");
        System.out.println("Concatenated string: '" + concatenated + "'");


        Integer sum = GenericsMethods.reduce(numbers, (a, b) -> a + b, 0);
        System.out.println("Sum of numbers: " + sum);


        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6)
        );

        List<Integer> sizes = GenericsMethods.map(listOfLists, List::size);
        Integer totalElements = GenericsMethods.reduce(sizes, (a, b) -> a + b, 0);
        System.out.println("Total elements in all lists: " + totalElements);


        List<String> emptyStrList = new ArrayList<>();
        String safeResult = GenericsMethods.reduce(emptyStrList, (a,b) -> a+b, "Empty!");
        System.out.println("Safe reduce on empty list: '" + safeResult + "'");


        System.out.println("\n---3.3.4 Коллекционирование");


        Map<Boolean, List<Integer>> partitioned = GenericsMethods.collectToGroups(
                numbers,
                n -> n > 0
        );
        System.out.println("Negative nums: " + partitioned.get(false));
        System.out.println("Positive nums: " + partitioned.get(true));

        // Пример 2: Группировка строк по длине
        List<String> mixedWords = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> groupedByLen = GenericsMethods.collectToGroups(
                mixedWords,
                String::length
        );
        System.out.println("Grouped by length: " + groupedByLen);


        List<String> duplicates = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        Map<String, List<String>> selfGrouped = GenericsMethods.collectToGroups(duplicates, s -> s);
        System.out.println("Unique strings (from keys): " + selfGrouped.keySet());

        System.out.println("\n---Работа завершена");
    }
}
