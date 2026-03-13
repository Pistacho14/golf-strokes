package edu.teamrocket.golfstrokes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    private Player player;
    private String initials;
    private Byte handicap;

    @BeforeEach
    void setUp() {
        initials = "MJ";
        handicap = (byte) 0;
        player = new Player(initials, handicap);
    }

    @Test
    void testConstructor() {
        assertNotNull(player);
        assertEquals(initials, player.getInitials());
        assertEquals(handicap, player.getHandicap());
    }
}
