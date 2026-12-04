
class Billing {

    static long toPaise(String rupees) {

        String[] parts = rupees.split("\\.");

        long r = Long.parseLong(parts[0]);
        long p = 0;

        if (parts.length > 1) {
            String decimal = parts[1];

            if (decimal.length() == 1)
                decimal = decimal + "0";

            p = Long.parseLong(decimal);
        }

        return r * 100 + p;
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        return "Rs. " + (paise / 100) + "." +
               String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        // 0.1 + 0.2
        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("Exact Sum: " + format(a + b));

        // Three items
        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        System.out.println("Original Total: " + format(total));

        // 12% Discount
        total = applyDiscount(total, 12);

        System.out.println("After Discount: " + format(total));

        // 18% GST
        total = addGst(total, 18);

        System.out.println("Final Bill: " + format(total));
    }
}

