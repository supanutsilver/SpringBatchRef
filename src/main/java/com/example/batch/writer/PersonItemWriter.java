package com.example.batch.writer;

import com.example.batch.model.Person;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;

public class PersonItemWriter implements ItemWriter<Person> {

    private static final Logger log = LoggerFactory.getLogger(PersonItemWriter.class);

    @Override
    public void write(Chunk<? extends Person> chunk) throws Exception {
        log.info("Writing chunk of {} persons", chunk.size());
        
        for (Person person : chunk) {
            log.info("Writing person: {}", person);
            // In a real application, you might write to a database, file, or external service
            // For this example, we're just logging the processed data
        }
        
        log.info("Finished writing chunk");
    }
}
