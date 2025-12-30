package com.wuubzi.pruebaTecnica.Repository;

import com.wuubzi.pruebaTecnica.Models.Task;
import com.wuubzi.pruebaTecnica.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {
}
