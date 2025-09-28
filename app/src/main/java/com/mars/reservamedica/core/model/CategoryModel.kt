package com.mars.reservamedica.core.model

import com.google.firebase.database.PropertyName

data class CategoryModel(
    @get:PropertyName("Id")
    @set:PropertyName("Id")
    var id: Int = 0,

    @get:PropertyName("Name")
    @set:PropertyName("Name")
    var name: String = "",

    @get:PropertyName("Picture")
    @set:PropertyName("Picture")
    var imageUrl: String = ""
) {
    constructor() : this(0, "", "")
}
