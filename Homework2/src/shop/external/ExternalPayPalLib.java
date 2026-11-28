package shop.external;

import java.util.Locale;

/** Simulated third-party API. The shop integrates it through PayPalAdapter. */
public final class ExternalPayPalLib {
    public void makeTransaction(double value, String currency) {
        System.out.printf(Locale.ROOT, "[PayPal API] Transaction accepted: %.2f %s.%n",
                value, currency);
    }
}
