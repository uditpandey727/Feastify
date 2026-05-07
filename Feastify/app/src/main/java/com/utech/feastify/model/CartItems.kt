package com.utech.feastify.model

data class CartItems(
    var foodNames: String ?= null,
    var foodPrices: String ?= null,
    var foodDescriptions: String ?= null,
    var foodImage: Int ?= null,
    var foodQuantity: Int ?= null,
)
