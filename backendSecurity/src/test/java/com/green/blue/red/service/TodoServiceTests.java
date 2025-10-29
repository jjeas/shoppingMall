package com.green.blue.red.service;

import ch.qos.logback.core.testUtil.FileToBufferUtil;
import com.green.blue.red.domain.Todo;
import com.green.blue.red.dto.PageRequestDTO;
import com.green.blue.red.dto.PageResponseDTO;
import com.green.blue.red.dto.TodoDTO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.swing.plaf.PanelUI;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.LongStream;

@SpringBootTest
@Slf4j
public class TodoServiceTests {
    @Autowired
    private TodoService service;
    @Autowired
    private ModelMapper mapper;

    @Test
    public void testRegister(){
        TodoDTO dto= TodoDTO.builder()
                .title("서비스테스트")
                .writer("이재오 서비스테스트")
                .dueDate(LocalDate.of(2025,10,01))
                .build();
        TodoDTO tno = service.register(dto);
        log.info("todoDto:{}",tno);
    }
    //문 1) 데이터 100개 추가
    @Test
    public void insertServiceDummmy(){

        List<Todo> list = LongStream.rangeClosed(1, 100).mapToObj(i ->
                new Todo(null, "제목" + i, "작성자" + i, true, LocalDate.of(2025, 1, (int) (i % 28)+1))
        ).toList();
        list.forEach(i->service.register(mapper.map(i,TodoDTO.class)));
    }

//    @Test
//    public  void mapTest(){
//        List<TodoDTO> evenList = service.list().stream().filter(i -> i.getTitle().length() % 2 == 0).toList();
//        List<TodoDTO> oddList = service.list().stream().filter(i -> i.getTitle().length() % 2 == 1).toList();
//        Map<String, List<Long>> map= new HashMap<>();
//        List<Long> tnoEvenList = evenList.stream().map(i -> i.getTno()).toList();
//        List<Long> tnoOddList = oddList.stream().map(i -> i.getTno()).toList();
//        map.put("홀수", tnoOddList);
//        map.put("짝수", tnoEvenList);
//        log.info("map={}",map);
//    }

    @Test
    public void testList(){
        PageRequestDTO pageRequestDTO= PageRequestDTO.builder()
                .page(2)
                .size(10)
                .build();
        PageResponseDTO<TodoDTO> response = service.list(pageRequestDTO);
        log.info("res:{}",response);
    }

}
