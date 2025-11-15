package com.example.languagelearningapp.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.languagelearningapp.models.Word;
import java.util.List;

@Dao
public interface WordDao {
    @Insert
    void insert(Word word);
    @Update
    void update(Word word);
    @Query("SELECT * FROM words")
    List<Word> getAll(); // if you want LiveData use LiveData<List<Word>>
}
