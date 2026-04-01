import java.util.List;

// 错误原因为：公共类 RentalService 必须在名为 RentalService.java 的文件中
public class RentalService {

    // 假设 ActiveRental 是一个实体类
    public void startRental(ActiveRental rental) {
        // 这里可以写具体逻辑
    }

    public void endRental(String rentalId) {
        // 这里可以写具体逻辑
    }

    public void cancelRental(String rentalId) {
        // 这里可以写具体逻辑
    }

    public List<ActiveRental> getActiveRentals() {
        // 这里可以写具体逻辑
        return null;
    }
}