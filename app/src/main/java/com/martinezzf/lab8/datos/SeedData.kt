package com.martinezzf.lab8.datos


object SeedData {

    val characters: List<CharacterEntity> = listOf(
        CharacterEntity(1,"Rick Sanchez","Alive","Human","Male","https://rickandmortyapi.com/api/character/avatar/1.jpeg"),
        CharacterEntity(2,"Morty Smith","Alive","Human","Male","https://rickandmortyapi.com/api/character/avatar/2.jpeg"),
        CharacterEntity(3,"Summer Smith","Alive","Human","Female","https://rickandmortyapi.com/api/character/avatar/3.jpeg"),
        CharacterEntity(4,"Beth Smith","Alive","Human","Female","https://rickandmortyapi.com/api/character/avatar/4.jpeg"),
        CharacterEntity(5,"Jerry Smith","Alive","Human","Male","https://rickandmortyapi.com/api/character/avatar/5.jpeg"),
        CharacterEntity(6,"Abadango Cluster Princess","Alive","Alien","Female","https://rickandmortyapi.com/api/character/avatar/6.jpeg"),
        CharacterEntity(7,"Abradolf Lincler","unknown","Human","Male","https://rickandmortyapi.com/api/character/avatar/7.jpeg"),
        CharacterEntity(8,"Adjudicator Rick","Dead","Human","Male","https://rickandmortyapi.com/api/character/avatar/8.jpeg"),
        CharacterEntity(9,"Agency Director","Dead","Human","Male","https://rickandmortyapi.com/api/character/avatar/9.jpeg"),
        CharacterEntity(10,"Alan Rails","Dead","Human","Male","https://rickandmortyapi.com/api/character/avatar/10.jpeg"),
        CharacterEntity(11,"Albert Einstein","Dead","Human","Male","https://rickandmortyapi.com/api/character/avatar/11.jpeg"),
        CharacterEntity(12,"Alexander","Dead","Human","Male","https://rickandmortyapi.com/api/character/avatar/12.jpeg"),
        CharacterEntity(13,"Alien Googah","unknown","Alien","unknown","https://rickandmortyapi.com/api/character/avatar/13.jpeg"),
        CharacterEntity(14,"Alien Morty","unknown","Alien","Male","https://rickandmortyapi.com/api/character/avatar/14.jpeg"),
        CharacterEntity(15,"Alien Rick","unknown","Alien","Male","https://rickandmortyapi.com/api/character/avatar/15.jpeg"),
        CharacterEntity(16,"Amish Cyborg","Dead","Alien","Male","https://rickandmortyapi.com/api/character/avatar/16.jpeg"),
        CharacterEntity(17,"Annie","Alive","Human","Female","https://rickandmortyapi.com/api/character/avatar/17.jpeg"),
        CharacterEntity(18,"Antenna Morty","Alive","Human","Male","https://rickandmortyapi.com/api/character/avatar/18.jpeg"),
        CharacterEntity(19,"Antenna Rick","unknown","Human","Male","https://rickandmortyapi.com/api/character/avatar/19.jpeg"),
        CharacterEntity(20,"Ants in my Eyes Johnson","unknown","Human","Male","https://rickandmortyapi.com/api/character/avatar/20.jpeg"),
    )

    val locations: List<LocationEntity> = listOf(
        LocationEntity(1,"Earth (C-137)","Planet","Dimension C-137"),
        LocationEntity(2,"Abadango","Cluster","unknown"),
        LocationEntity(3,"Citadel of Ricks","Space station","unknown"),
        LocationEntity(4,"Worldender's lair","Planet","unknown"),
        LocationEntity(5,"Anatomy Park","Microverse","Dimension C-137"),
        LocationEntity(6,"Interdimensional Cable","TV","unknown"),
        LocationEntity(7,"Immortality Field Resort","Resort","unknown"),
        LocationEntity(8,"Post-Apocalyptic Earth","Planet","Post-Apocalyptic Dimension"),
        LocationEntity(9,"Purge Planet","Planet","Replacement Dimension"),
        LocationEntity(10,"Venzenulon 7","Planet","unknown"),
        LocationEntity(11,"Bepis 9","Planet","unknown"),
        LocationEntity(12,"Cronenberg Earth","Planet","Cronenberg Dimension"),
        LocationEntity(13,"Nuptia 4","Planet","unknown"),
        LocationEntity(14,"Giant's Town","Fantasy town","Fantasy Dimension"),
        LocationEntity(15,"Bird World","Planet","unknown"),
        LocationEntity(16,"St. Gloopy Noops Hospital","Space station","unknown"),
        LocationEntity(17,"Earth (5-126)","Planet","Dimension 5-126"),
        LocationEntity(18,"Mr. Goldenfold's dream","Dream","Dimension C-137"),
        LocationEntity(19,"Gromflom Prime","Planet","Replacement Dimension"),
        LocationEntity(20,"Earth (Replacement Dimension)","Planet","Replacement Dimension"),
    )
}
