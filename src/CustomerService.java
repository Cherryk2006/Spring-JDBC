@Service
public class CustomerService {
    private final CustomerDao dao;

    public CustomerService(CustomerDao dao) {
        this.dao = dao;
    }

    public void test() {
        dao.add(new Customer("John Doe", "john@gmail.com", "123-45-6789"));

        Optional<Customer> customer = dao.findById(1L);
        customer.ifPresent(System.out::println);

        List<Customer> all = dao.getAll();
        all.forEach(System.out::println);
    }
}