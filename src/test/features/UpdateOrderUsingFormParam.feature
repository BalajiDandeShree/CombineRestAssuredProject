Feature: Validate Update Order feature using form param using stripe API
  I want to update a stripe order using this feature

  Scenario Outline:Validate Update Order feature with valid details using stripe order
    Given user update customer using below data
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
    When user call update customer API for "<Customer_ID>"
    Then user validate the updated data


    Examples:
      | Customer_ID        | Email         | Name         | Phone | City | Country | Line1 | Line2 | Postal_Code | State | Description | Preferred_Locales | Shipping_Name | Shipping_City |
      | cus_Toa6SAelGWTykd | test@test.com | Balaji Dande |       |      |         |       |       |             |       |             |                   |               |               |

