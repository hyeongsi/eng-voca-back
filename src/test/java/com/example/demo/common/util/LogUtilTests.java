package com.example.demo.common.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LogUtilTests {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @Nested
    @DisplayName("기본 타입 처리")
    class PrimitiveTest {

        @Test
        @DisplayName("null 객체 로그 출력")
        void returnNullString_whenObjectIsNull() {
            String result = LogUtil.toLogString(null);
            assertThat(result).isEqualTo("null");
        }

        @Test
        @DisplayName("기본 타입 및 출력")
        void returnString_whenObjectIsPrimitiveOrString() {
            assertThat(LogUtil.toLogString("hello")).isEqualTo("hello");
            assertThat(LogUtil.toLogString(123)).isEqualTo("123");
            assertThat(LogUtil.toLogString(1L)).isEqualTo("1");
            assertThat(LogUtil.toLogString(true)).isEqualTo("true");
        }

        @Test
        @DisplayName("Object 배열 출력")
        void returnString_whenObjectIsPrimitiveOrStringArray() {
            Object[] arr = { "hello", 10, 1L, true, new TestUser(1L, "aa")};
            String result = LogUtil.toLogString(arr);

            System.out.println(result);

            assertThat(result)
                    .contains("hello")
                    .contains("10")
                    .contains("1")
                    .contains("true")
                    .contains("\"id\":1,\"name\":\"aa\",\"testUser2\":null");
        }
    }

    @Nested
    @DisplayName("컬렉션 타입 처리")
    class CollectionTest {

        @Test
        @DisplayName("List<String> 출력")
        void returnArrayString_whenObjectIsStringList() {
            List<String> list = List.of("a", "b", "c");
            String result = LogUtil.toLogString(list);

            assertThat(result).isEqualTo("[\"a\",\"b\",\"c\"]");
        }

        @Test
        @DisplayName("List<TestUser> 출력")
        void returnArrayString_whenObjectIsTestUserList() {
            List<TestUser> list = List.of(
                    new TestUser(1L, "a"),
                    new TestUser(2L, "b"),
                    new TestUser(3L, "c", new TestUser2(4L, "d")));
            String result = LogUtil.toLogString(list);

            assertThat(result).isEqualTo("[{\"id\":1,\"name\":\"a\",\"testUser2\":null},{\"id\":2,\"name\":\"b\",\"testUser2\":null},{\"id\":3,\"name\":\"c\",\"testUser2\":{\"id\":4,\"name\":\"d\"}}]");
        }

        @Test
        @DisplayName("Map 출력")
        void returnJsonString_whenObjectIsStringObjectMap() {
            Map<String, Object> map = new HashMap<>();
            map.put("id", 1);
            map.put("name", "kim");

            String result = LogUtil.toLogString(map);

            assertThat(result)
                    .contains("id")
                    .contains("1")
                    .contains("name")
                    .contains("kim");
        }
    }

    @Nested
    @DisplayName("클래스 타입 처리")
    class ClassTest {

        @Test
        @DisplayName("일반 DTO 객체 JSON 출력")
        void returnJsonString_whenObjectIsClass() {
            TestUser user = new TestUser(1L, "park");

            String result = LogUtil.toLogString(user);

            assertThat(result)
                    .contains("\"id\":1")
                    .contains("\"name\":\"park\"");
        }
    }

    // 테스트용 DTO
    static class TestUser {
        private Long id;
        private String name;
        private TestUser2 testUser2;

        public TestUser(Long id, String name) {
            this.id = id;
            this.name = name;
        }

        public TestUser(Long id, String name, TestUser2 testUser2) {
            this.id = id;
            this.name = name;
            this.testUser2 = testUser2;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public TestUser2 getTestUser2() {
            return testUser2;
        }
    }

    static class TestUser2 {
        private Long id;
        private String name;

        public TestUser2(Long id, String name) {
            this.id = id;
            this.name = name;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }


}
