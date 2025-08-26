<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;
use App\Models\Product;

class ProductController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        //
        return response()->json([
               'data' => Product::all()->map(fn($p) => [
                'id' => $p->id,
                'name' => $p->name,
                'price' => (float)$p->price,
                'image_url' => $p->image_url,
           ])
        ]);
        }
}
