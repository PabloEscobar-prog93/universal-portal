package ru.test.model;

import lombok.*;
import org.postgresql.util.PGmoney;

import java.net.URL;
import java.util.Date;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(of = "id")
public class Game {

    private int id;

    private UUID userId;

    private String title;

    private String description;

    private String avatar;

    private String genre;

    private String path;

    private Date date;

    private PGmoney money;

    private URL link;
}
