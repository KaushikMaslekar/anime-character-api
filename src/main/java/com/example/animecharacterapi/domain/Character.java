package com.example.animecharacterapi.domain;

import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "characters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Character {

    @Id
    private String id;

    private String name;

    private String role;

    private CharacterStatus status;

    @Builder.Default
    private List<String> tags = new ArrayList<>();

    private String categoryId;
}
