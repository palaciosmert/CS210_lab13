import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class lab13Test {

    private lab13 lab;
    private Integer[] expectedResult1;
    private Integer[] expectedResult2;
    private Integer[] expectedResult3;

    private String inputFile = "lab13_input_data.txt";
    private String expectedFile = "lab13_expected_results.txt";

    @BeforeEach
    public void setUp() throws IOException {

        lab = new lab13();
        lab.readData(inputFile);

        List<Integer> result1List = new ArrayList<>();
        List<Integer> result2List = new ArrayList<>();
        List<Integer> result3List = new ArrayList<>();

        int section = 0;  // 1 = result1, 2 = result2, 3 = result3

        try (BufferedReader br = new BufferedReader(new FileReader(expectedFile))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) continue;

                if (line.equalsIgnoreCase("result1")) {
                    section = 1;
                    continue;
                }
                else if (line.equalsIgnoreCase("result2")) {
                    section = 2;
                    continue;
                }
                else if (line.equalsIgnoreCase("result3")) {
                    section = 3;
                    continue;
                }

                int value = Integer.parseInt(line);

                if (section == 1) result1List.add(value);
                else if (section == 2) result2List.add(value);
                else if (section == 3) result3List.add(value);
                else throw new IllegalStateException("Format hatası: bölüm etiketi gelmeden sayı okundu.");
            }
        }

        expectedResult1 = result1List.toArray(new Integer[0]);
        expectedResult2 = result2List.toArray(new Integer[0]);
        expectedResult3 = result3List.toArray(new Integer[0]);
    }

    @Test
    public void testGetTotalCount() {
        assertEquals(1000, lab.getTotalCount());
    }

    @Test
    public void testGetOddCount() {
        assertEquals(507, lab.getOddCount());
    }

    @Test
    public void testGetEvenCount() {
        assertEquals(493, lab.getEvenCount());
    }

    @Test
    public void testGetDistinctGreaterThanFiveCount() {
        assertEquals(94, lab.getDistinctGreaterThanFiveCount());
    }

    @Test
    public void testGetResult1() {
        assertArrayEquals(expectedResult1, lab.getResult1());
    }

    @Test
    public void testGetResult2() {
        assertArrayEquals(expectedResult2, lab.getResult2());
    }

    @Test
    public void testGetResult3() {
        assertArrayEquals(expectedResult3, lab.getResult3());
    }
}


