package com.green.blue.red.service;

import com.green.blue.red.domain.Todo;
import com.green.blue.red.dto.PageRequestDTO;
import com.green.blue.red.dto.PageResponseDTO;
import com.green.blue.red.dto.TodoDTO;
import com.green.blue.red.repository.TodoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor //생성자 자동 주입(auto injection)
public class TodoServiceImpl implements TodoService{
    private final ModelMapper mapper;
    private final TodoRepository   repository;
    @Override
    public TodoDTO register(TodoDTO dto) {
        Todo todo= mapper.map(dto , Todo.class);
        Todo savedTodo=repository.save(todo);
        log.info("저장된 데이터 service:{}",savedTodo);
        return mapper.map(savedTodo , TodoDTO.class);
    }

    @Override
    public PageResponseDTO<TodoDTO> list(PageRequestDTO pageRequestDTO) {
        Pageable pageable = PageRequest.of(pageRequestDTO.getPage()-1, pageRequestDTO.getSize(), Sort.by("tno").descending());
        Page<Todo> result= repository.findAll(pageable);
        List<TodoDTO> dtoList=result.getContent().stream().map(i->mapper.map(i,TodoDTO.class)).toList();
        long totalCount = result.getTotalElements();
        PageResponseDTO<TodoDTO> responseDTO= PageResponseDTO.<TodoDTO>withAll()
                .dtoList(dtoList)
                .pageRequestDTO(pageRequestDTO)
                .totalCount(totalCount)
                .build();
        return responseDTO;
    }

    @Override
    public TodoDTO get(Long tno) {
        return mapper.map(repository.findById(tno) , TodoDTO.class);
    }

    @Override
    public int remove(Long tno) {
        repository.deleteById(tno);
        return 1;
    }

    @Override
    public void modify(TodoDTO dto) {
        log.info("2) controller 로부터 넘어온 dto : {}" ,dto);
        //수정하려면 조회를 한다
        Todo todo=  repository.findById(dto.getTno()).get();
        todo= todo.builder()
                .title(dto.getTitle())
                .dueDate(dto.getDueDate())
                .writer(dto.getWriter())
                .tno(dto.getTno())
                .build(); //dto(브라우저(리액트로부터 입력된 정보를) entity에 저장하고 db에 저장
        log.info("3) dto적용 후 entity service: {}" ,todo);
        repository.save(todo);//수정후의 데이터 저장
    }
}
