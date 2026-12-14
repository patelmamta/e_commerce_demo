package org.example.seeder;

import org.example.enums.OrderStatus;
import org.example.enums.PaymentStatus;
import org.example.models.*;
import org.example.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final ItemRepository itemRepository;
    private final OrderRepository orderRepository;
    private final PaymentRespository paymentRespository;
    private final OrderItemRepository orderItemRepository;
    DataSeeder(
            ProductRepository productRepository,
            CustomerRepository customerRepository,
            ItemRepository itemRepository,
            OrderRepository orderRepository,
            PaymentRespository paymentRespository,
            OrderItemRepository orderItemRepository
    ) {
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
        this.paymentRespository = paymentRespository;
        this.customerRepository = customerRepository;
        this.itemRepository = itemRepository;
    }
    @Override
    public void run(String... args) throws Exception {
        if(productRepository.findAll().stream().count() == 0) {
            Product product1 = new Product();
            product1.setCategory("Macbook");
            product1.setName("Pro");
            productRepository.save(product1);

            Product product2 = new Product();
            product2.setCategory("Mobile");
            product2.setName("iPhone");
            productRepository.save(product2);
            Item item1 = new Item();
            item1.setProduct(product1);
            item1.setSize("128");
            itemRepository.save(item1);

            Item item2 = new Item();
            item2.setSize("256");
            item2.setProduct(product1);
            itemRepository.save(item2);

            Customer customer = new Customer();
            customer.setEmail("test@gmail.com");
            customer.setName("Test");
            customerRepository.save(customer);

            Order order = new Order();
            order.setCustomer(customer);
            order.setOrderStatus(OrderStatus.PENDING);
            orderRepository.save(order);

            OrderItem orderItem1 = new OrderItem();
            orderItem1.setItem(item1);
            orderItem1.setOrder(order);
            OrderItem orderItem2 = new OrderItem();
            orderItem2.setItem(item2);
            orderItem2.setOrder(order);
            orderItemRepository.save(orderItem1);
            orderItemRepository.save(orderItem2);
            Payment payment = new Payment();
            payment.setOrder(order);
            payment.setPaymentStatus(PaymentStatus.REJECTED);
            paymentRespository.save(payment);

            Payment payment1 = new Payment();
            payment1.setOrder(order);
            payment1.setPaymentStatus(PaymentStatus.PAID);
            paymentRespository.save(payment1);


        } else {
            System.out.println("Data already seeded");
        }
    }
}
