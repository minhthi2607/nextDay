public class NextDayCalculator {

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 4 == 0 && year % 100 != 0) {
            return true;
        }
        return false;
    }

    public static int[] getDateOfMonth31(int date, int month) {
        if (date == 31) {
            return new int[]{
                    1, month + 1
            };
        } else {
            return new int[]{date + 1, month};
        }
    }

    public static int[] getDateOfMonth30(int date, int month) {
        if (date == 30) {
            return new int[]{1, month + 1};
        } else {
            return new int[]{date + 1, month};
        }
    }

    public static int[] getDateOfMonth28(int date, int month, int year) {
        if (isLeapYear(year)) {
            if (date == 29) {
                return new int[]{1, month + 1};
            }
        } else {
            if (date == 28) {
                return new int[]{1, month + 1};
            }
        }
        return new int[]{date + 1, month};
    }

    public static int[] getNextDay(int date, int month, int year) {

        int[] nextDay;
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                nextDay= getDateOfMonth31(date, month);
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                nextDay= getDateOfMonth30(date, month);
                break;


            case 2:
                nextDay= getDateOfMonth28(date, month, year);
                break;
            default:
                return new int[]{date, month};
        }

        if(nextDay[1] > 12){
            nextDay[1] = 1;
            year++;
        }
        return new int[]{nextDay[0], nextDay[1], year};
    }
}
