package bvn;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Category> categories = new ArrayList<>();

        do{
            System.out.println("\n--- QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Vui lòng chọn chức năng: ");
            int choice =  sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Nhập ID vật phẩm");
                    int id = sc.nextInt();
                    System.out.print("Nhập tên sản phẩm: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá sản phẩm: ");
                    double price = sc.nextDouble();
                    Category newCategory = new Category(id, name, price);
                    categories.add(newCategory);
                    System.out.println("Đã thêm sản phẩm thành công!");
                    break;
                case 2:
                    System.out.println("\n--- Danh Sách Sản Phẩm ---");
                    for(int i = 0; i< categories.size(); i++){
                        System.out.println(categories.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Nhập ID sản phẩm cần cập nhật: ");
                    int idToUpdate = sc.nextInt();
                    for (Category category : categories) {
                        if (idToUpdate == category.getId()) {
                            System.out.print("Nhập tên mới: ");
                            String newName = sc.nextLine().trim();
                            category.setName(newName);
                            System.out.print("Nhập giá mới: ");
                            double newPrice = sc.nextDouble();
                            category.setPrice(newPrice);
                        } else {
                            System.out.println("Không tìm thấy sản phẩm với ID: " + idToUpdate);
                        }
                    }
                    break;
                case 4:
                    System.out.print("Nhập ID sản phẩm cần xóa: ");
                    int idToDelete = sc.nextInt();
                    for(Category p: categories){
                        if (idToDelete == p.getId()) {
                            categories.remove(idToDelete);
                            System.out.println("Sản phẩm đã được xóa thành công!");
                        } else {
                            System.out.println("Không tìm thấy sản phẩm với ID: " + idToDelete);
                        }
                    }
                    break;
                case 5: System.exit(0);
                    break;
                default:
                    System.out.println("Chức năng không tồn tại. Vui lòng chọn lại.");
            }
        } while(true);




    }
}