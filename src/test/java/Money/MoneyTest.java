package Money;

import org.junit.Assert;
import org.junit.Test;

public class MoneyTest {

    @Test
    public void moneyTest() {
        String money = Money.format(1000.0);
        Assert.assertEquals("$1000.00", money);
    }

    @Test
    public void negativeMoneyTest() {
        String money = Money.format(-1000.0);
        Assert.assertEquals("-$1000.00", money);
    }

    @Test
    public void euroMoneyTest() {
        String money = Money.format(-1000.0, "€");
        Assert.assertEquals("-€1000.00", money);
    }

    @Test(expected = IllegalArgumentException.class)
    public void notNullExceptionMoneyTest() {
        Money.format(-1000.0, null);
    }

}
