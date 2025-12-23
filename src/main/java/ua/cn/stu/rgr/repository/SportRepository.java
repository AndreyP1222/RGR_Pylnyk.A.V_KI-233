package ua.cn.stu.rgr.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ua.cn.stu.rgr.entity.Olympiad;
import ua.cn.stu.rgr.entity.Sport;

@Repository
public interface SportRepository extends JpaRepository<Sport, Long> {
    
    List<Sport> findByOlympiad(Olympiad olympiad);
    
    List<Sport> findByOlympiadId(Long olympiadId);
    
    List<Sport> findByCategory(String category);
    
    List<Sport> findByNameContainingIgnoreCase(String name);
}
