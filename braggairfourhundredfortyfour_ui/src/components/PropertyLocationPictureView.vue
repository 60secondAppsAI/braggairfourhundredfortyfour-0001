<template> 


    <div>
        <div class="row card-container">
            <div class="col propertyLocation-card" v-for="propertyLocation in propertyLocations" :key="propertyLocation.propertyLocationId">
                <div class="propertyLocation-info">
                
                         <div class="propertyLocation-image">
                            <img :src="require('@/assets/a01.png')" alt="PropertyLocation image" class="propertyLocation-img" />
                        </div>

        		<div class="propertyLocation-name"><a :href="'#propertyLocation/' +  propertyLocation.propertyLocationId"  target="_blank" class="propertyLocation-link">{{ propertyLocation.propertyId }}</a></div>
		  	        		<div class="propertyLocation-detail">{{ propertyLocation.locationId }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        propertyLocations: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.propertyLocation-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.propertyLocation-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.propertyLocation-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.propertyLocation-info {
    margin-top: 0px;
}

.propertyLocation-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.propertyLocation-details p {
    margin-top: 0px;
    text-align: left;
}

.propertyLocation-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.propertyLocation-image {
	height: 200px;

}

.propertyLocation-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
