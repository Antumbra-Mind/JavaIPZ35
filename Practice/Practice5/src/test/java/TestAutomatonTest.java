import org.example.TestAutomaton;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestAutomatonTest {

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource(value = {
            "'',          S",
            "abc,         S",
            "T,           1",
            "TE,          2",
            "TES,         3",
            "TEST,        F",
            "abcTES,      3",
            "abcTESTabc,  F",
            "TESTabc,     F",
            "abcTEST,     F",
            "TESTTEST,    F",
            "TEX,         S",
            "TESX,        S",
            "TEXT,        1",
            "test,        S",
            "TEsT,        1"
    })
    void shouldReturnCorrectState(String input, String expected) {
        assertEquals(expected, TestAutomaton.run(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "TTEST,       F",
            "TTTTEST,     F",
            "TETEST,      F",
            "TETETEST,    F",
            "abcTTESTabc, F",
            "TTES,        3",
            "TETES,       3",
            "TT,          1"
    })
    void shouldFindTestEvenWithExtraT(String input, String expected) {
        assertEquals(expected, TestAutomaton.run(input));
    }
}