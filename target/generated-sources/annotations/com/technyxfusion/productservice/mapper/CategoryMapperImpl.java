package com.technyxfusion.productservice.mapper;

import com.technyxfusion.productservice.dto.CategoryDTO;
import com.technyxfusion.productservice.models.Category;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-23T11:12:27+0530",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 23.0.2 (Oracle Corporation)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public CategoryDTO toDto(Category category) {
        if ( category == null ) {
            return null;
        }

        CategoryDTO.CategoryDTOBuilder categoryDTO = CategoryDTO.builder();

        categoryDTO.id( category.getId() );
        categoryDTO.title( category.getTitle() );
        categoryDTO.description( category.getDescription() );

        return categoryDTO.build();
    }

    @Override
    public Category toEntity(CategoryDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Category.CategoryBuilder category = Category.builder();

        category.id( dto.getId() );
        category.title( dto.getTitle() );
        category.description( dto.getDescription() );

        return category.build();
    }

    @Override
    public List<CategoryDTO> toDtoList(List<Category> list) {
        if ( list == null ) {
            return null;
        }

        List<CategoryDTO> list1 = new ArrayList<CategoryDTO>( list.size() );
        for ( Category category : list ) {
            list1.add( toDto( category ) );
        }

        return list1;
    }

    @Override
    public List<Category> toEntityList(List<CategoryDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Category> list1 = new ArrayList<Category>( list.size() );
        for ( CategoryDTO categoryDTO : list ) {
            list1.add( toEntity( categoryDTO ) );
        }

        return list1;
    }
}
