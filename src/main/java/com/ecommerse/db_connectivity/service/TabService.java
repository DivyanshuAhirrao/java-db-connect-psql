package com.ecommerse.db_connectivity.service;

import com.ecommerse.db_connectivity.entity.Tab;
import com.ecommerse.db_connectivity.repository.TabRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TabService {
    private final TabRepository tabRepository;

    public TabService(TabRepository tabRepository){
        this.tabRepository= tabRepository;
    }

    public Tab createTab(Tab tab){
       return tabRepository.save(tab);
    }

    public Object getAllTabs(){
        return tabRepository.findAll();
    }

}
