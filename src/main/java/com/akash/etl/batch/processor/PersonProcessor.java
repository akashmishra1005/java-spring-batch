package com.akash.etl.batch.processor;

import com.akash.etl.domain.Person;
import com.akash.etl.dto.PersonDto;
import com.akash.etl.service.TransformService;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PersonProcessor implements ItemProcessor<PersonDto, Person> {

    @Autowired
    private TransformService transformService;
    @Override
    public Person process(PersonDto dto) throws Exception {
        System.out.println("************ Processing: ***********" + dto);
        return transformService.transform(dto);
    }
}
