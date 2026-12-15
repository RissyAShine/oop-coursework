
package ru.spbstu.lab1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HeroTest {

    @Test
    void movesByWalking() {
        Hero hero = new Hero(new WalkingStrategy());

        assertEquals(
                "Герой идёт пешком: Castle -> Forest",
                hero.move("Castle", "Forest")
        );
    }

    @Test
    void movesByHorse() {
        Hero hero = new Hero(new HorseStrategy());

        assertEquals(
                "Герой едет на лошади: Castle -> Forest",
                hero.move("Castle", "Forest")
        );
    }

    @Test
    void movesByFlying() {
        Hero hero = new Hero(new FlyingStrategy());

        assertEquals(
                "Герой летит: Castle -> Forest",
                hero.move("Castle", "Forest")
        );
    }

    @Test
    void changesMovementStrategy() {
        Hero hero = new Hero(new WalkingStrategy());

        assertEquals(
                "Герой идёт пешком: Castle -> Forest",
                hero.move("Castle", "Forest")
        );

        hero.setStrategy(new HorseStrategy());

        assertEquals(
                "Герой едет на лошади: Forest -> Village",
                hero.move("Forest", "Village")
        );

        hero.setStrategy(new FlyingStrategy());

        assertEquals(
                "Герой летит: Village -> Castle",
                hero.move("Village", "Castle")
        );
    }

    @Test
    void rejectsNullStrategyInConstructor() {
        assertThrows(NullPointerException.class,
                () -> new Hero(null));
    }

    @Test
    void rejectsNullStrategyWhenChanging() {
        Hero hero = new Hero(new WalkingStrategy());

        assertThrows(NullPointerException.class,
                () -> hero.setStrategy(null));
    }
}
