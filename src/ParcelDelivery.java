
public class ParcelDelivery {
    public static void main(String[] args) {

        boolean fragile = true;
        boolean perishable = false;
        boolean express = true;
        int distance = 250;

        int score = 0;


        if (fragile) {
            score = score + 40;
        }

        if (perishable) {
            score = score + 50;
        }

        if (express) {
            score = score + 30;
        }

        if (distance > 200) {
            score = score + 20;
        }


        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        }
        else if (score >= 40) {
            tier = "Tier-2 Fast";
        }
        else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score);
        System.out.println("Tier: " + tier);
    }
}
