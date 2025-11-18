public class CreditPaymentService {

    public int calculate(double creditAmount, int periodInMonths, double rate) {
        double monthlyRate = rate / 100 / 12; // Месячная процентная ставка

        double compoundFactor = Math.pow(1 + monthlyRate, periodInMonths); // Промежуточный расчёт: (1 + r)^n

        double annuityCoefficient = (monthlyRate * compoundFactor) / (compoundFactor - 1); // Аннуитетный коэффициент

        double monthlyPayment = creditAmount * annuityCoefficient; // Ежемесячный платёж = Сумма кредита * аннуитет.коэф.

        return (int) monthlyPayment;
    }
}
