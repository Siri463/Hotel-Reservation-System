package testcases;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import dao.RoomDAO;
import model.Room;
import exceptions.RoomNotAvailableException;


public class RoomDAOTest {

    RoomDAO roomDAO = new RoomDAO();

    //Test 1: Valid Room ID (Room exists and available)
    @Test
    public void testValidRoom() {
        int roomId = 101;
        assertDoesNotThrow(() -> roomDAO.getRoomById(roomId));
    }

    //Test 2: Invalid Room ID (Does not exist)
    @Test
    public void testInvalidRoomId() {
        int roomId = 9999;
        Exception exception = assertThrows(RoomNotAvailableException.class,
                () -> roomDAO.getRoomById(roomId));
        assertEquals("Room not found!", exception.getMessage());
    }

    //Test 3: Room Price Check → Valid Data Returns Positive Price
    @Test
    public void testRoomPriceIsPositive() throws Exception {
        int roomId = 101;
        Room room = roomDAO.getRoomById(roomId);
        assertTrue(room.getPrice() > 0);
    }
}
