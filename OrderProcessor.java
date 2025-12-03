public class OrderProcessor {

    private final DiscountService discountService;
    private final LogService logService;
    private final UserType userType;
    private final PaymentType paymentType;

    public OrderProcessor(
            DiscountService discountService,
            LogService logService,
            UserType userType,
            PaymentType paymentType
    ) {
        this.discountService = discountService;
        this.logService = logService;
        this.userType = userType;
        this.paymentType = paymentType;
    }

    public void processOrder(OrderRequest request) {
        logService.log("Order processing started...");
        double discount = discountService.calculateDiscount(userType);
        
        System.out.println("Payment Type: " + paymentType);
        System.out.println("User Type: " + userType);
        System.out.println("Applied Discount: " + discount);
    }
}
