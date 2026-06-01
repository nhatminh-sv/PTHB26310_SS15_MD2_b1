import java.util.*;
import java.time.LocalDate;

public class ss15 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== MENU CHÍNH =====");
            System.out.println("1. Quản lý phim");
            System.out.println("2. Quản lý môn học");
            System.out.println("3. Quản lý sản phẩm & đơn hàng");
            System.out.println("0. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    movieMenu();
                    break;
                case 2:
                    subjectMenu();
                    break;
                case 3:
                    productOrderMenu();
                    break;
                case 0:
                    System.exit(0);
            }
        }
    }

    // =====================================================
    // BÀI 1 - QUẢN LÝ PHIM
    // =====================================================

    static class Movie {
        private String id;
        private String title;
        private String director;
        private LocalDate releaseDate;
        private double rating;

        public Movie(String id, String title, String director,
                     LocalDate releaseDate, double rating) {
            this.id = id;
            this.title = title;
            this.director = director;
            this.releaseDate = releaseDate;
            this.rating = rating;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public double getRating() {
            return rating;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setDirector(String director) {
            this.director = director;
        }

        public void setRating(double rating) {
            this.rating = rating;
        }

        @Override
        public String toString() {
            return id + " | " + title + " | "
                    + director + " | " + releaseDate
                    + " | Rating: " + rating;
        }
    }

    static class MovieManager<T> {
        ArrayList<T> list = new ArrayList<>();
    }

    static void movieMenu() {

        ArrayList<Movie> movies = new ArrayList<>();

        while (true) {

            System.out.println("\n--- QUẢN LÝ PHIM ---");
            System.out.println("1. Thêm");
            System.out.println("2. Sửa");
            System.out.println("3. Xóa");
            System.out.println("4. Hiển thị");
            System.out.println("5. Tìm theo tên");
            System.out.println("6. Rating > 8");
            System.out.println("0. Quay lại");

            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {

                case 1:
                    try {

                        System.out.print("ID: ");
                        String id = sc.nextLine();

                        System.out.print("Tên: ");
                        String title = sc.nextLine();

                        System.out.print("Đạo diễn: ");
                        String director = sc.nextLine();

                        System.out.print("Ngày phát hành (yyyy-mm-dd): ");
                        LocalDate date =
                                LocalDate.parse(sc.nextLine());

                        System.out.print("Rating: ");
                        double rating =
                                Double.parseDouble(sc.nextLine());

                        movies.add(new Movie(
                                id,title,director,date,rating));

                    } catch (Exception e) {
                        System.out.println("Dữ liệu không hợp lệ!");
                    }
                    break;

                case 2:

                    System.out.print("Nhập ID cần sửa: ");
                    String idEdit = sc.nextLine();

                    for (Movie m : movies) {
                        if (m.getId().equals(idEdit)) {

                            System.out.print("Tên mới: ");
                            m.setTitle(sc.nextLine());

                            System.out.print("Đạo diễn mới: ");
                            m.setDirector(sc.nextLine());

                            System.out.print("Rating mới: ");
                            m.setRating(
                                    Double.parseDouble(sc.nextLine())
                            );
                        }
                    }
                    break;

                case 3:

                    System.out.print("ID cần xóa: ");
                    String idDel = sc.nextLine();

                    movies.removeIf(
                            m -> m.getId().equals(idDel)
                    );
                    break;

                case 4:

                    for (Movie m : movies)
                        System.out.println(m);

                    break;

                case 5:

                    System.out.print("Tên phim: ");
                    String key = sc.nextLine();

                    boolean found = false;

                    for (Movie m : movies) {
                        if (m.getTitle()
                                .toLowerCase()
                                .contains(key.toLowerCase())) {

                            System.out.println(m);
                            found = true;
                        }
                    }

                    if (!found)
                        System.out.println("Không tìm thấy phim");

                    break;

                case 6:

                    for (Movie m : movies) {
                        if (m.getRating() > 8)
                            System.out.println(m);
                    }
                    break;

                case 0:
                    return;
            }
        }
    }

    // =====================================================
    // BÀI 2 - QUẢN LÝ MÔN HỌC
    // =====================================================

    static class Subject {

        String code;
        String name;
        int credits;
        String startDate;

        public Subject() {}

        public Subject(String code, String name,
                       int credits, String startDate) {

            this.code = code;
            this.name = name;
            this.credits = credits;
            this.startDate = startDate;
        }

        @Override
        public String toString() {

            return code + " | " +
                    name + " | " +
                    credits + " | " +
                    startDate;
        }
    }

    static class SubjectManager<T> {
        ArrayList<T> list = new ArrayList<>();
    }

    static void subjectMenu() {

        ArrayList<Subject> subjects = new ArrayList<>();

        while (true) {

            System.out.println("\n--- QUẢN LÝ MÔN HỌC ---");
            System.out.println("1. Hiển thị");
            System.out.println("2. Thêm");
            System.out.println("3. Xóa");
            System.out.println("4. Tìm theo tên");
            System.out.println("5. Lọc tín chỉ > 3");
            System.out.println("0. Quay lại");

            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {

                case 1:

                    for (Subject s : subjects)
                        System.out.println(s);

                    break;

                case 2:

                    try {

                        System.out.print("Code: ");
                        String code = sc.nextLine();

                        System.out.print("Tên: ");
                        String name = sc.nextLine();

                        System.out.print("Tín chỉ: ");
                        int credits =
                                Integer.parseInt(sc.nextLine());

                        if (credits < 0 || credits > 10)
                            throw new Exception();

                        System.out.print("Ngày bắt đầu: ");
                        String date = sc.nextLine();

                        subjects.add(
                                new Subject(
                                        code,
                                        name,
                                        credits,
                                        date
                                )
                        );

                    } catch (Exception e) {
                        System.out.println(
                                "Tín chỉ không hợp lệ!"
                        );
                    }

                    break;

                case 3:

                    System.out.print("Code cần xóa: ");
                    String removeCode =
                            sc.nextLine();

                    boolean deleted = false;

                    Iterator<Subject> it =
                            subjects.iterator();

                    while (it.hasNext()) {

                        Subject s = it.next();

                        if (s.code.equals(removeCode)) {

                            it.remove();
                            deleted = true;
                        }
                    }

                    if (!deleted)
                        System.out.println(
                                "Không tìm thấy môn học"
                        );

                    break;

                case 4:

                    System.out.print("Tên môn: ");
                    String search =
                            sc.nextLine();

                    boolean found = false;

                    for (Subject s : subjects) {

                        if (s.name.toLowerCase()
                                .contains(search.toLowerCase())) {

                            System.out.println(s);
                            found = true;
                        }
                    }

                    if (!found)
                        System.out.println(
                                "Không có môn học phù hợp"
                        );

                    break;

                case 5:

                    for (Subject s : subjects) {

                        if (s.credits > 3)
                            System.out.println(s);
                    }

                    break;

                case 0:
                    return;
            }
        }
    }

    // =====================================================
    // BÀI 3 - QUẢN LÝ SẢN PHẨM & ĐƠN HÀNG
    // =====================================================

    static class Product {

        int id;
        String name;
        double price;

        public Product(
                int id,
                String name,
                double price) {

            this.id = id;
            this.name = name;
            this.price = price;
        }

        @Override
        public String toString() {

            return id + " | "
                    + name + " | "
                    + price;
        }
    }

    static class Order {

        int orderId;

        List<Product> products =
                new ArrayList<>();

        public Order(int orderId) {
            this.orderId = orderId;
        }

        void addProduct(Product p) {
            products.add(p);
        }

        double total() {

            double sum = 0;

            for (Product p : products)
                sum += p.price;

            return sum;
        }
    }

    static void productOrderMenu() {

        List<Product> products =
                new ArrayList<>();

        Map<String, Order> orders =
                new HashMap<>();

        while (true) {

            System.out.println(
                    "\n--- QUẢN LÝ ĐƠN HÀNG ---");

            System.out.println(
                    "1. Thêm sản phẩm");

            System.out.println(
                    "2. Xóa sản phẩm");

            System.out.println(
                    "3. Hiển thị sản phẩm");

            System.out.println(
                    "4. Tạo đơn hàng");

            System.out.println(
                    "5. Xem tổng tiền đơn");

            System.out.println(
                    "0. Quay lại");

            int ch =
                    Integer.parseInt(sc.nextLine());

            try {

                switch (ch) {

                    case 1:

                        System.out.print("ID: ");
                        int id =
                                Integer.parseInt(
                                        sc.nextLine());

                        System.out.print("Tên: ");
                        String name =
                                sc.nextLine();

                        System.out.print("Giá: ");
                        double price =
                                Double.parseDouble(
                                        sc.nextLine());

                        if (price <= 0)
                            throw new Exception(
                                    "Giá phải > 0");

                        products.add(
                                new Product(
                                        id,
                                        name,
                                        price));

                        break;

                    case 2:

                        System.out.print(
                                "ID xóa: ");

                        int remove =
                                Integer.parseInt(
                                        sc.nextLine());

                        boolean ok =
                                products.removeIf(
                                        p -> p.id == remove);

                        if (!ok)
                            throw new Exception(
                                    "Không tồn tại");

                        break;

                    case 3:

                        for (Product p :
                                products)

                            System.out.println(p);

                        break;

                    case 4:

                        System.out.print(
                                "Mã đơn: ");

                        String orderId =
                                sc.nextLine();

                        Order order =
                                new Order(1);

                        for (Product p :
                                products)

                            order.addProduct(p);

                        orders.put(
                                orderId,
                                order);

                        break;

                    case 5:

                        System.out.print(
                                "Mã đơn: ");

                        String key =
                                sc.nextLine();

                        if (!orders.containsKey(key))
                            throw new Exception(
                                    "Đơn không tồn tại");

                        System.out.println(
                                "Tổng tiền = "
                                        + orders.get(key)
                                        .total());

                        break;

                    case 0:
                        return;
                }

            } catch (Exception e) {

                System.out.println(
                        "Lỗi: "
                                + e.getMessage());

            }
        }
    }
}