import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class AssistantTest {

	@Test
	void gettersReturnConstructorValuesFromTeachingAssistant() {
		TeachingAssistant assistant = new TeachingAssistant("alice", 2021);

		assertEquals("alice", assistant.getName());
		assertEquals(2021, assistant.getYear());
	}

}
