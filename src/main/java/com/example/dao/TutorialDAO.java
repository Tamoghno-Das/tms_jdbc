package com.example.dao;

import com.example.exception.DatabaseOperationException;
import com.example.exception.TutorialNotFoundException;
import com.example.model.Tutorial;

import java.sql.SQLException;
import java.util.List;

public interface TutorialDAO {
    void add(Tutorial tutorial) throws DatabaseOperationException, SQLException;

    Tutorial getTutorialById(int id) throws TutorialNotFoundException, DatabaseOperationException, SQLException;

    void updateTutorial(Tutorial tutorial) throws TutorialNotFoundException, DatabaseOperationException, SQLException;

    void deleteTutorial(int id) throws TutorialNotFoundException, DatabaseOperationException, SQLException;

    List<Tutorial> getAllTutorials() throws DatabaseOperationException;
}

