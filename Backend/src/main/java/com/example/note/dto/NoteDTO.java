package com.example.note.dto;

import com.example.note.model.Tags;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Data used to create or update a note")
public record NoteDTO(
        @NotBlank(message = "Title must not be empty")
        @Schema(description = "Title of the note", example = "Grocery list", requiredMode = Schema.RequiredMode.REQUIRED)
        String title,

        @NotBlank(message = "Content must not be empty")
        @Schema(description = "Main content of the note", example = "Milk, eggs, bread", requiredMode = Schema.RequiredMode.REQUIRED)
        String content,

        @Schema(description = "Category tag of the note")
        Tags tag,

        @Schema(description = "Whether the note is pinned", example = "false")
        boolean pin
) {
    public NoteDTO(String title, String content, Tags tag) {
        this(title, content, tag, false);
    }
}
