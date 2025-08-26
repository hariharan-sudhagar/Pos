<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;
use Illuminate\Support\Facades\Storage;

class Product extends Model
{
    protected $fillable = ['name','price','image_path'];
    protected $appended = ['image_url'];

    public function getImageUrlAttribute(): ?string {
        if (!$this->image_path) return null;
        
        // If it's already a full URL (like from Unsplash), return as is
        if (filter_var($this->image_path, FILTER_VALIDATE_URL)) {
            return $this->image_path;
        }
        
        // Otherwise, treat as local storage path
        return Storage::url($this->image_path);
    }
}