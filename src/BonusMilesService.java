public class BonusMilesService {
    public int calculate(int price) {

        if (price <= 0) {
            return 0;
        }
        return price / 20;
    }
}
