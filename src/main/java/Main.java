import java.time.LocalDate;
public class Main {

    public static void main(String[] args){

        //int list

        FixedList<Integer> numbers =
                new FixedList<>(3);

        numbers.add(10);
        numbers.add(3);
        numbers.add(92);

        //exceeds max
        numbers.add(43);

        System.out.println(numbers.getItems().size());

        //local date
        FixedList<LocalDate> dates = new FixedList<>(2);
            new FixedList<>(2);

            dates.add(LocalDate.now());
            dates.add(LocalDate.now());

            //invalid
        System.out.println(dates.getItems().size());

    }

}
