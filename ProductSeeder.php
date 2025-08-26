<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\Product;

class ProductSeeder extends Seeder
{
    public function run(): void
    {
        $items = [
            [
                'name' => 'Coca Cola 330ml',
                'price' => 40,
                'image_path' => 'https://pinkdot.com/cdn/shop/files/coke-20ozbottle-prodimg_1_480x.webp?v=1721861975'
            ],
            [
                'name' => 'Pizza Slice',
                'price' => 120,
                'image_path' => 'https://images.pexels.com/photos/315755/pexels-photo-315755.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Burger Deluxe',
                'price' => 150,
                'image_path' => 'https://images.pexels.com/photos/1639557/pexels-photo-1639557.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'French Fries',
                'price' => 80,
                'image_path' => 'https://images.pexels.com/photos/1893556/pexels-photo-1893556.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Iced Coffee',
                'price' => 100,
                'image_path' => 'https://images.pexels.com/photos/312418/pexels-photo-312418.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Chocolate Cake',
                'price' => 200,
                'image_path' => 'https://images.pexels.com/photos/291528/pexels-photo-291528.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Orange Juice',
                'price' => 60,
                'image_path' => 'https://healthmylifestyle.com/wp-content/uploads/2023/01/Fresh-squeezed-orange-juice-featured.jpg'
            ],
            [
                'name' => 'Pasta Alfredo',
                'price' => 180,
                'image_path' => 'https://images.pexels.com/photos/1279330/pexels-photo-1279330.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Vanilla Ice Cream',
                'price' => 90,
                'image_path' => 'https://images.pexels.com/photos/1362534/pexels-photo-1362534.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Club Sandwich',
                'price' => 110,
                'image_path' => 'https://images.pexels.com/photos/1633525/pexels-photo-1633525.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Cappuccino',
                'price' => 120,
                'image_path' => 'https://images.pexels.com/photos/302899/pexels-photo-302899.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Glazed Donut',
                'price' => 50,
                'image_path' => 'https://images.pexels.com/photos/1028714/pexels-photo-1028714.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Caesar Salad',
                'price' => 130,
                'image_path' => 'https://images.pexels.com/photos/1059905/pexels-photo-1059905.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Hot Dog',
                'price' => 70,
                'image_path' => 'https://images.pexels.com/photos/4518843/pexels-photo-4518843.jpeg?auto=compress&cs=tinysrgb&w=400'
            ],
            [
                'name' => 'Milkshake',
                'price' => 110,
                'image_path' => 'https://images.pexels.com/photos/103566/pexels-photo-103566.jpeg?auto=compress&cs=tinysrgb&w=400'
            ]
        ];

        foreach ($items as $it) {
            Product::create($it);
        }
    }
}