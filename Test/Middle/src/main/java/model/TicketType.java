package model;

public enum TicketType {
    NORMAL{
        @Override
        public double calculatePrice(double basePrice){
            return basePrice;
        }
    },

    VIP {
        @Override
        public double calculatePrice(double basePrice) {
            return basePrice * 1.5;
        }
    },

    STUDENT {
        @Override
        public double calculatePrice(double basePrice) {
            return basePrice * 0.8;
        }
    };

    public abstract double calculatePrice(double basePrice);

}
