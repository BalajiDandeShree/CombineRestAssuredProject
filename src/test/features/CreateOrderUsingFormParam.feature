Feature: Validate Create Order feature using form param using stripe API
  I want to create a stripe order using this feature

  Scenario Outline:Validate Create Order feature with valid details using stripe order
    Given user create customer using below data
      | FieldName         | Value               |
      | City              | <City>              |
      | Country           | <Country>           |
      | Line1             | <Line1>             |
      | Line2             | <Line2>             |
      | Postal_Code       | <Postal_Code>       |
      | State             | <State>             |
      | Description       | <Description>       |
      | Email             | <Email>             |
      | Name              | <Name>              |
      | Phone             | <Phone>             |
      | Preferred_Locales | <Preferred_Locales> |
      | Shipping_City     | <Shipping_City>     |
      | Shipping_Name     | <Shipping_Name>     |
    When user call create customer API
    Then user validate the response

    Examples:
      | Email         | Name   | Phone | City | Country | Line1 | Line2 | Postal_Code | State | Description   | Preferred_Locales | Shipping_Name | Shipping_City |
      | test@test.com | Balaji | 1212  | Pune | India   | Road  | Road1 | 2322        | MMaha | Test Customer | Hindi             | DTC           | Parli         |
