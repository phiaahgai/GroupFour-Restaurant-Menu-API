# Group 4 — Restaurant Menu API: Assignment Requirements

## Project objective

Build a REST API for a restaurant to organise its menu into categories (for example Starters, Mains and Drinks) and manage the dishes in each category.

## Entities specified in the assignment

### Category

- `Long id`
- `String name`
- `String description`

### MenuItem

- `Long id`
- `String name`
- `String description`
- `double price`
- `boolean available`
- `Category category`

Relationship: One Category can have many MenuItem records. MenuItem holds the `@ManyToOne` side.

## Validation rules

1. All name fields must not be blank.
2. A category name must be unique.
3. Price must be greater than 0.
4. Description must not be longer than 255 characters.

## Required endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/categories` | List all categories |
| GET | `/api/categories/{id}` | Get one Category |
| POST | `/api/categories` | Create a Category |
| PUT | `/api/categories/{id}` | Update a Category |
| DELETE | `/api/categories/{id}` | Delete a Category |
| GET | `/api/menu-items` | List all menu items |
| GET | `/api/menu-items/{id}` | Get one MenuItem |
| POST | `/api/menu-items` | Create a MenuItem linked to a Category |
| PUT | `/api/menu-items/{id}` | Update a MenuItem |
| DELETE | `/api/menu-items/{id}` | Delete a MenuItem |
| GET | `/api/categories/{id}/menu-items` | Extra: list the dishes in one category |
