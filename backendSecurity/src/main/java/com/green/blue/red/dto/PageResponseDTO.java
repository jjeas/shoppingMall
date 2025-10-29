package com.green.blue.red.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Data
public class PageResponseDTO<E> {
    private List<E> dtoList; // 해당 페이지의 todo DATA
    private List<Integer> pageNumList; // 페이지 번호를 표시하기 위한 목록
    private PageRequestDTO pageRequestDTO; // react로부터 받은 정보를 다시 response에 실어보내야 이동할 때 같이 따라다님
    //예를들어 다시 돌아왔는데 첫 페이지로 가면 이상하잖아
    //검색하고 검색 결과에서 다시 돌아가는데 첫페이지로 가면 이상하잖아.
    private boolean prev, next;// 이전 페이지가 있는가 없는가? 이전 페이지가 있으면 이전가기 버튼이 없어야 겠죠
    private int totalCount, prevPage, nextPage, totalPage, current;
    //총데이터의 갯수 , 이전페이지 , 다음 페이지 , 총페이지갯수(총 페이지의 갯수를 알아야 하단에 이동할수 있도록버튼을 만들수 있곘죠)
    //current는현재 페이지

    //생성자
    @Builder(builderMethodName = "withAll")
    public PageResponseDTO(List<E> dtoList, PageRequestDTO pageRequestDTO, long totalCount) {
        this.dtoList = dtoList;
        this.pageRequestDTO = pageRequestDTO;
        this.totalCount = (int) totalCount;
        int end = (int) (Math.ceil(pageRequestDTO.getPage() / 10.0)) * 10;
        int start = end - 9;
        int last = (int) (Math.ceil((totalCount / (double) pageRequestDTO.getSize())));
        end = end > last ? last : end;
        this.prev = start > 1;
        this.next = totalCount > end * pageRequestDTO.getSize();

        this.pageNumList = IntStream.rangeClosed(start, end).boxed().collect(Collectors.toList());
        if (prev) this.prevPage = start - 1;
        if (next) this.nextPage = end + 1;
        this.totalPage = this.pageNumList.size();
        this.current = pageRequestDTO.getPage();
    }
}