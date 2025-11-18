public class Main {

    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();

        double monthlyPayment1 = service.calculate(1_000_000, 12, 9.99);
        System.out.println("Ежемесячный платёж (1 000 000 руб., 12 мес., 9,9%): " + monthlyPayment1);

        double monthlyPayment2 = service.calculate(1_000_000, 24, 9.99);
        System.out.println("Ежемесячный платёж (1 000 000 руб., 24 мес., 9,9%): " + monthlyPayment2);

        double monthlyPayment3 = service.calculate(1_000_000, 36, 9.99);
        System.out.println("Ежемесячный платёж (1 000 000 руб., 36 мес., 9,9%): " + monthlyPayment3);
    }
}
