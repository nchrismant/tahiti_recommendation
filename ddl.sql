CREATE TABLE positions (
    id_position INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    latitude FLOAT NOT NULL,
    longitude FLOAT NOT NULL
);

CREATE TABLE sites (
    id_site INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    type VARCHAR(20) NOT NULL,
    id_position INT NOT NULL REFERENCES positions(id_position) 
);

CREATE TABLE hotels (
    id_hotel INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(40) NOT NULL,
    stars FLOAT NOT NULL,
    price INT NOT NULL,
    id_position INT NOT NULL REFERENCES positions(id_position)
);

CREATE TABLE transports (
    id_transport INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(10) NOT NULL,
    prix INT NOT NULL,
    id_position_a INT NOT NULL REFERENCES positions(id_position),
    id_position_b INT NOT NULL REFERENCES positions(id_position)
);




INSERT INTO positions(latitude,longitude) VALUES
 (-17.74519,-149.56643)
,(-17.516958816,-149.500006344)
,(-17.54306,-149.57364)
,(-17.6,-149.53333)
,(-17.6323,-149.6139)
,(-17.52461,-149.51922)
,(-17.54027,-149.56701)
,(-17.54118,-149.57025)
,(-17.76071,-149.39015)
,(-17.69666,-149.58054)
,(-17.5333,-149.567)
,(-17.535,-149.5696)
,(-17.479447,-149.791052)
,(-17.524239,-149.3905)
,(-17.77758,-149.25755)
,(-17.54342,-149.57416)
,(-17.535296339,-149.568628243)
,(-17.6167,-149.467)
,(-17.54063,-149.572)
,(-17.60017,-149.612521)
,(-17.61528,-149.49678)
,(-17.5438,-149.58072)
,(-17.61597,-149.53325)
,(-17.66776,-149.59127)
,(-17.665205,-149.595345)
,(-17.667242,-149.308723)
,(-17.571431,-149.618671)
,(-17.545326,-149.585908)
,(-17.602692,-149.613668)
,(-17.518395,-149.507081)
,(-17.534451,-149.568919)
,(-17.590559071156054,-149.82569420039272)
,(-17.622508826648495,-149.611168354721)
,(-17.479755105135848,-149.8039260517194)
,(-17.48229287077838,-149.8303764076053)
,(-17.58025001098777,-149.84775303406548);

INSERT INTO sites (name, type, id_position) VALUES
 ('Grottes de MARAA','historical',1)
,('Cascades de Faarumai','leisure',2)
,('Musée de la Perle Robert Wan','leisure',3)
,('Cascade de la vallée de fautaua','leisure',4)
,('Musée de Tahiti et des Îles - Te Fare','historical',5)
,('Maison & Musée James Norman Hall','historical',6)
,('Cathédrale Notre-Dame de Papeete','historical',7)
,('Parc Bougainville','leisure',8)
,('Jardin d''Eau de Vaipahi','leisure',9)
,('Marae ''Ārahurahu','historical',10)
,('Place Vai''ete','leisure',11)
,('Mairie de Papeete','historical',12)
,('Aremiti','leisure',13)
,('Le trou du souffleur d''Arahoho','leisure',14)
,('Belvédère de Taravao','leisure',15)
,('Temple de Siloama','historical',16)
,('Fā''ati City','historical',17)
,('Mont ''Orohena','leisure',18)
,('Place Jacques Chirac','historical',19)
,('Dive and Sea Tahiti','leisure',20)
,('Mont Aorai','leisure',21)
,('Te Fare Tauhiti Nui Maison de la Culture','leisure',22)
,('Mont Marau','leisure',23)
,('Marae Ta''ata','historical',24);

INSERT INTO hotels(name,hotel_range,price,id_position) VALUES
 ('Penson Te Miti',2,67,25)
,('Fare Arearea',2,141,26)
,('InterContinental',4.5,324,27)
,('Hilton Hotel Tahiti',3.5,455,28)
,('Te Moana Tahit Resort',4,266,29)
,('Le Tahiti by Pearl Resorts',4,300,30)
,('Hotel Kon tiki Tahiti',2.5,125,31)
,('Fare Aute Beach',2,153,32)
,('Tahiti la Ora Beach Resort',4,427,33)
,('Manava Beach Resort & Spa Hotel Moorea',4,376,34)
,('Fare Om',1,38,35)
,('Moorea Surf Inn',2,81,36);
